package com.bytedance.android.livesdk.utils;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_FIX_UNZIP_SECURITY;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes30.dex */
public class FileUtil {
    public static boolean removeDir(File file) {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        removeDir(file2);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    }
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static void unZipFolder(String str, String str2) {
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry != null) {
                String name = nextEntry.getName();
                if (LiveConfigSettingKeysCollection$LIVE_FIX_UNZIP_SECURITY.INSTANCE.getValue().booleanValue()) {
                    if (name.contains("../")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unZipFolder slip exception; name=");
                        sb.append(name);
                        sb.append(", outPath=");
                        sb.append(str2);
                        sb.append(", zipFilePath=");
                        sb.append(str);
                        ALogger.e("FileUtil", StringBuilderCache.release(sb));
                        SafetyGuard.ensureNotReachHere(new SecurityException("live unzip slip exception;"));
                    } else if (!new File(str2, name).getCanonicalPath().startsWith(new File(str2).getCanonicalPath())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("unZipFolder slip exception; name=");
                        sb2.append(name);
                        sb2.append(", outPath=");
                        sb2.append(str2);
                        sb2.append(", zipFilePath=");
                        sb2.append(str);
                        ALogger.e("FileUtil", StringBuilderCache.release(sb2));
                        SafetyGuard.ensureNotReachHere(new SecurityException("live unzip slip exception;"));
                    }
                }
                if (nextEntry.isDirectory()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str2);
                    sb3.append(File.separator);
                    sb3.append(name);
                    new File(StringBuilderCache.release(sb3)).mkdirs();
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str2);
                    sb4.append(File.separator);
                    sb4.append(name);
                    File file = new File(StringBuilderCache.release(sb4));
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    } else {
                        file.getParentFile().mkdirs();
                    }
                    file.createNewFile();
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i = zipInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            bufferedOutputStream.write(bArr, 0, i);
                        }
                    }
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                }
            } else {
                zipInputStream.close();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("UNZIP FINISH; zipFilePath=");
                sb5.append(str);
                sb5.append(", outPath=");
                sb5.append(str2);
                ALogger.i("FileUtil", StringBuilderCache.release(sb5));
                return;
            }
        }
    }
}
