package com.bytedance.router.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.regex.Matcher;

/* loaded from: classes3.dex */
public class ClassUtils {
    public static final String SECONDARY_FOLDER_NAME;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code_cache");
        sb.append(File.separator);
        sb.append("secondary-dexes");
        SECONDARY_FOLDER_NAME = StringBuilderCache.release(sb);
    }

    public static boolean isYunOS() {
        try {
            String property = System.getProperty("ro.yunos.version");
            String property2 = System.getProperty("java.vm.name");
            if (property2 == null || !property2.toLowerCase().contains("lemur")) {
                if (property == null) {
                    return false;
                }
                if (property.trim().length() <= 0) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ro.uti.ClassUtils", "isYunOS", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isVMMultidexCapable() throws NumberFormatException {
        try {
            if (isYunOS()) {
                if (Integer.valueOf(System.getProperty("ro.build.version.sdk")).intValue() >= 21) {
                    return true;
                }
            } else {
                String property = System.getProperty("java.vm.version");
                if (property != null) {
                    try {
                        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(property);
                        if (matcher != null && matcher.matches()) {
                            try {
                                int i = Integer.parseInt(matcher.group(1));
                                int i2 = Integer.parseInt(matcher.group(2));
                                if (i <= 2) {
                                    if (i == 2 && i2 >= 1) {
                                        return true;
                                    }
                                } else {
                                    return true;
                                }
                            } catch (NumberFormatException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ro.uti.ClassUtils", "isVMMultidexCapable", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                return false;
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ro.uti.ClassUtils", "isVMMultidexCapable", "java/lang/Throwable", ProfileManager.VERSION);
                        return false;
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ro.uti.ClassUtils", "isVMMultidexCapable", "java/lang/Exception", ProfileManager.VERSION);
        }
        return false;
    }

    public static SharedPreferences getMultiDexPreferences(Context context) {
        return KevaSpAopHook.getSharedPreferences(context, "multidex.version", 4);
    }

    public static List<String> getSourcePaths(Context context) throws IOException {
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 0);
        File file = new File(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.sourceDir);
        ArrayList arrayList = new ArrayList();
        arrayList.add(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.sourceDir);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getName());
        sb.append(".classes");
        String strRelease = StringBuilderCache.release(sb);
        if (!isVMMultidexCapable()) {
            int i = getMultiDexPreferences(context).getInt("dex.number", 1);
            File file2 = new File(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.dataDir, SECONDARY_FOLDER_NAME);
            for (int i2 = 2; i2 <= i; i2++) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(i2);
                sb2.append(".zip");
                File file3 = new File(file2, StringBuilderCache.release(sb2));
                if (file3.isFile()) {
                    arrayList.add(file3.getAbsolutePath());
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Missing extracted secondary dex file '");
                    sb3.append(file3.getPath());
                    sb3.append("'");
                    throw new IOException(StringBuilderCache.release(sb3));
                }
            }
        }
        return arrayList;
    }

    public static List<String> getFileNameByPackageName(Context context, String str) throws IOException {
        DexFile dexFile;
        ArrayList arrayList = new ArrayList();
        for (String str2 : getSourcePaths(context)) {
            if (str2.endsWith(".zip")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(".tmp");
                dexFile = DexFile.loadDex(str2, StringBuilderCache.release(sb), 0);
            } else {
                dexFile = new DexFile(str2);
            }
            Enumeration<String> enumerationEntries = dexFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                String strNextElement = enumerationEntries.nextElement();
                if (strNextElement.contains(str)) {
                    arrayList.add(strNextElement);
                }
            }
        }
        return arrayList;
    }
}
