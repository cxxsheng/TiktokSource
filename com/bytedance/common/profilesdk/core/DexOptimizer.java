package com.bytedance.common.profilesdk.core;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.core.Dex2oat;
import com.bytedance.common.profilesdk.util.CmdUtils;
import com.bytedance.common.profilesdk.util.FileUtils;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.common.profilesdk.util.PathUtils;
import com.bytedance.common.profilesdk.util.VersionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class DexOptimizer {
    public static String getOatFileExtension() {
        if (Build.VERSION.SDK_INT >= 26) {
            return ".odex";
        }
        return ".dex";
    }

    public static boolean compileAllSecondaryDex() {
        Logger.d("Compiling Secondary Dex with PMS");
        String[] bgDexoptOptions = getBgDexoptOptions(true, true);
        int i = 0;
        while (!CmdUtils.execCmd(bgDexoptOptions)) {
            Logger.d("pms compile try again");
            i++;
            if (i >= 5) {
                EnsureManager.ensureNotReachHere(Arrays.toString(bgDexoptOptions));
                return false;
            }
        }
        return true;
    }

    public static boolean compilePrimaryDex() {
        boolean z;
        Logger.d("Compiling Primary Dex with PMS");
        boolean z2 = false;
        String[] bgDexoptOptions = getBgDexoptOptions(false, true);
        int i = 0;
        while (true) {
            long creationTime = FileUtils.getCreationTime(AppContext.getPackageImagePath());
            CmdUtils.execCmd(bgDexoptOptions);
            if (FileUtils.getCreationTime(AppContext.getPackageImagePath()) > creationTime) {
                z = true;
            } else {
                z = false;
            }
            EnsureManager.ensureTrue(z, "Failed to update image");
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Image update -> ");
                sb.append(AppContext.getPackageImagePath());
                Logger.d(StringBuilderCache.release(sb));
                z2 = true;
                break;
            }
            i++;
            if (i >= 2) {
                break;
            }
        }
        EnsureManager.ensureTrue(z2, Arrays.toString(bgDexoptOptions));
        return z2;
    }

    public static void cleanupOatFiles(String str) {
        String str2;
        File file = new File(str);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            str2 = ".odex";
        } else {
            str2 = ".dex";
        }
        File file2 = new File(str.replace(str2, ".art"));
        if (file2.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
        if (i >= 26) {
            File file3 = new File(str.replace(".odex", ".vdex"));
            if (file3.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
            }
        }
    }

    public static boolean replaceOat(String str, String str2) {
        boolean zMoveOatFiles = moveOatFiles(str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(".temp");
        cleanupOatFiles(StringBuilderCache.release(sb));
        return zMoveOatFiles;
    }

    public static boolean renameFile(File file, String str) {
        boolean zRenameTo = file.renameTo(new File(str));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renameResult : ");
        sb.append(zRenameTo);
        sb.append(" from ");
        sb.append(file);
        sb.append(", to ");
        sb.append(str);
        Logger.d(StringBuilderCache.release(sb));
        return zRenameTo;
    }

    public static String[] getBgDexoptOptions(boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("cmd");
        arrayList.add("package");
        arrayList.add("compile");
        if (z2) {
            arrayList.add("-f");
        }
        arrayList.add("-r");
        arrayList.add("bg-dexopt");
        if (z) {
            arrayList.add("--secondary-dex");
        }
        arrayList.add(AppContext.getPackageName());
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean moveOatFiles(String str, String str2) {
        String str3;
        boolean zRenameFile;
        File file = new File(str);
        if (file.exists()) {
            renameFile(file, str2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            str3 = ".odex";
        } else {
            str3 = ".dex";
        }
        File file2 = new File(str.replace(str3, ".art"));
        if (file2.exists()) {
            zRenameFile = renameFile(file2, str2.replace(str3, ".art"));
        } else {
            zRenameFile = false;
        }
        File file3 = new File(str.replace(str3, ".vdex"));
        if (file3.exists()) {
            renameFile(file3, str2.replace(str3, ".vdex"));
        }
        return zRenameFile;
    }

    public static boolean compileFully(String str, String str2, String str3, String str4) {
        List<String> compileOptions = CompileOptionsProvider.getCompileOptions(str, str2, str3, str4);
        Dex2oat.Builder builder = new Dex2oat.Builder();
        builder.addOptions(compileOptions);
        if (builder.build().run() == 0) {
            return true;
        }
        return false;
    }

    public static boolean makeImage(String str, String str2, String str3, String str4) {
        if (!VersionUtils.supportDex2oat()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(File.separator);
        sb.append("temp");
        sb.append(getOatFileExtension());
        String strRelease = StringBuilderCache.release(sb);
        if (!compileFully(str, strRelease, str3, str4)) {
            Logger.d("Failed to compile image");
            return false;
        }
        return replaceOat(strRelease, PathUtils.getOatFilePath(str, str2));
    }
}
