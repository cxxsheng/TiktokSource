package com.bytedance.common.profilesdk.util;

import O.O;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.DexImageLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import dalvik.system.BaseDexClassLoader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public class SoUtils {
    public static HashMap<String, String> sSoVersions;

    public static void checkSoList() {
        if (sSoVersions != null) {
            return;
        }
        sSoVersions = new HashMap<>();
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContext.getApplicationContext()), "/jato_lib/");
        String[] list = file.list();
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (str.endsWith(".ver")) {
                String strSubstring = str.substring(0, str.length() - 4);
                try {
                    HashMap<String, String> map = sSoVersions;
                    new StringBuilder();
                    map.put(strSubstring, FileUtils.readFile(O.C(file.getAbsolutePath(), "/", str)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.pro41.uti.SoUtils", "checkSoList", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else if (!str.endsWith(".so")) {
                FileUtils.deleteFile(new File(file, str));
            }
        }
    }

    public static String getSoVersionPath(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContext.getApplicationContext()));
        sb.append("/jato_lib/");
        sb.append(str);
        sb.append(".ver");
        return StringBuilderCache.release(sb);
    }

    public static String getUnpackedSoPath(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContext.getApplicationContext()));
        sb.append("/jato_lib/");
        sb.append("lib");
        sb.append(str);
        sb.append(".so");
        return StringBuilderCache.release(sb);
    }

    public static File getAppSo(String str) {
        String strMapLibraryName = System.mapLibraryName(str);
        new StringBuilder();
        String strC = O.C(AppContext.getContext().getApplicationInfo().nativeLibraryDir, File.separator, strMapLibraryName);
        File file = new File(strC);
        if (file.exists()) {
            return file;
        }
        Logger.d(O.C("SoUtils: ", strC, " dont exist, search in classloader"));
        try {
            ClassLoader classLoader = DexImageLoader.class.getClassLoader();
            while (!(classLoader instanceof BaseDexClassLoader) && classLoader.getParent() != null) {
                classLoader = classLoader.getParent();
            }
            if (classLoader instanceof BaseDexClassLoader) {
                Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(classLoader);
                Field declaredField2 = obj.getClass().getDeclaredField("nativeLibraryDirectories");
                declaredField2.setAccessible(true);
                Iterator it = ((List) declaredField2.get(obj)).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    File file2 = new File((File) it.next(), System.mapLibraryName(str));
                    try {
                        if (!file2.exists()) {
                            file = file2;
                        } else {
                            file = file2;
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        file = file2;
                        CatcherTrace.reportThrowable(th, "c.b.com.pro41.uti.SoUtils", "getAppSo", "java/lang/Throwable", ProfileManager.VERSION);
                        Logger.e(O.C("Failed to get library path, ", str), th);
                        Logger.d(O.C("SoUtils: lib ", str, " not found"));
                        return file;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Logger.d(O.C("SoUtils: lib ", str, " not found"));
        return file;
    }

    public static boolean checkSoAvailable(String str, String str2) {
        if (!str2.equals(sSoVersions.get(str))) {
            return false;
        }
        return new File(getUnpackedSoPath(str)).exists();
    }

    public static void checkAndUnpackSo(String str, String str2) {
        checkSoList();
        if (!checkSoAvailable(str, str2)) {
            File file = new File(getUnpackedSoPath(str));
            file.getParentFile().mkdirs();
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            Logger.d("doUnpackLibrary: " + file);
            if (unpackLibrary(AppContext.getApplicationContext(), str, file) == null) {
                sSoVersions.put(file.getName(), str2);
                try {
                    FileUtils.writeFile(new File(getSoVersionPath(str)), str2, false);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.pro41.uti.SoUtils", "checkAndUnpackSo", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public static String unpackLibrary(Context context, String str, File file) throws IOException {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String strUnpackLibrary = unpackLibrary(applicationInfo.sourceDir, str, file);
        if (strUnpackLibrary == null) {
            return null;
        }
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null) {
            for (String str2 : strArr) {
                strUnpackLibrary = unpackLibrary(str2, str, file);
                if (strUnpackLibrary == null) {
                    return null;
                }
            }
        }
        return strUnpackLibrary;
    }

    public static String unpackLibrary(String str, String str2, File file) throws IOException {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        try {
            zipFile = new ZipFile(new File(str), 1);
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lib/");
                String str3 = Build.CPU_ABI;
                sb.append(str3);
                sb.append("/");
                sb.append(System.mapLibraryName(str2));
                ZipEntry entry = zipFile.getEntry(StringBuilderCache.release(sb));
                if (entry == null) {
                    int iIndexOf = str3.indexOf(45);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("lib/");
                    if (iIndexOf <= 0) {
                        iIndexOf = str3.length();
                    }
                    sb2.append(str3.substring(0, iIndexOf));
                    sb2.append("/");
                    sb2.append(System.mapLibraryName(str2));
                    String strRelease = StringBuilderCache.release(sb2);
                    entry = zipFile.getEntry(strRelease);
                    if (entry == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Library entry not found:");
                        sb3.append(strRelease);
                        String strRelease2 = StringBuilderCache.release(sb3);
                        IoUtil.close((Closeable) null);
                        IoUtil.close((Closeable) null);
                        IoUtil.close(zipFile);
                        return strRelease2;
                    }
                }
                file.createNewFile();
                inputStream = zipFile.getInputStream(entry);
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = null;
                    zipFile2 = zipFile;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
                fileOutputStream = null;
                zipFile2 = zipFile;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStream.read(bArr);
                if (i > 0) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    IoUtil.close(fileOutputStream);
                    IoUtil.close(inputStream);
                    IoUtil.close(zipFile);
                    return null;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            zipFile2 = zipFile;
            try {
                CatcherTrace.reportThrowable(th, "c.b.com.pro41.uti.SoUtils", "unplib", "java/lang/Throwable", ProfileManager.VERSION);
                return th.getMessage();
            } finally {
                IoUtil.close(fileOutputStream);
                IoUtil.close(inputStream);
                IoUtil.close(zipFile2);
            }
        }
    }
}
