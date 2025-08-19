package com.ss.android.vesdk;

import X.C02P1;
import android.os.StatFs;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public class VEFileUtils {
    public static int com_ss_android_vesdk_VEFileUtils_131378956_android_os_StatFs_getAvailableBlocks(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104011, statFs)) {
            return statFs.getAvailableBlocks();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104011, statFs, objArr)) {
            return statFs.getAvailableBlocks();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(131378956);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int availableBlocks = statFs.getAvailableBlocks();
        heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, Integer.valueOf(availableBlocks), extraInfo, true);
        return availableBlocks;
    }

    public static int com_ss_android_vesdk_VEFileUtils_2058532788_android_os_StatFs_getBlockCount(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104014, statFs)) {
            return statFs.getBlockCount();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104014, statFs, objArr)) {
            return statFs.getBlockCount();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(2058532788);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int blockCount = statFs.getBlockCount();
        heliosApiHook.postInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, Integer.valueOf(blockCount), extraInfo, true);
        return blockCount;
    }

    public static boolean mkdir(String str) {
        return new File(str).mkdirs();
    }

    public static void close(ZipFile zipFile) throws IOException {
        if (zipFile == null) {
            return;
        }
        try {
            zipFile.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFileUtils", "clo", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    public static void deleteFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static boolean exists(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static String getFileExtension(String str) {
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf >= 0 && iLastIndexOf < str.length() - 1) {
            return str.substring(iLastIndexOf + 1).toUpperCase();
        }
        return "";
    }

    public static String getFileNameWithoutExtension(String str) {
        int iLastIndexOf;
        String fileName = getFileName(str);
        if (fileName != null && fileName.length() > 0 && (iLastIndexOf = fileName.lastIndexOf(46)) > 0) {
            return fileName.substring(0, iLastIndexOf);
        }
        return fileName;
    }

    public static String getFilePathWithoutExtension(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            return str.substring(0, iLastIndexOf);
        }
        return str;
    }

    public static String getParentFilePath(String str) {
        if (str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            return str.substring(0, iLastIndexOf);
        }
        return null;
    }

    public static boolean isAndroidUriPath(String str) {
        if (str != null) {
            if (str.startsWith("content:") || str.startsWith("file:")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean canWrite(File file) {
        if (file != null && file.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(".");
            sb.append(System.currentTimeMillis());
            File file2 = new File(file, StringBuilderCache.release(sb));
            boolean zMkdir = file2.mkdir();
            if (zMkdir) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
            return zMkdir;
        }
        return false;
    }

    public static void close(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFileUtils", "clo", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    public static long getAllBytes(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            if (!TextUtils.isEmpty(str) && new File(str).exists()) {
                StatFs statFs = new StatFs(str);
                return statFs.getBlockSize() * com_ss_android_vesdk_VEFileUtils_2058532788_android_os_StatFs_getBlockCount(statFs);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFileUtils", "getAllBytes", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return 0L;
    }

    public static long getAvailableBytes(String str) {
        try {
            if (!TextUtils.isEmpty(str) && new File(str).exists()) {
                StatFs statFs = new StatFs(str);
                return statFs.getBlockSize() * com_ss_android_vesdk_VEFileUtils_131378956_android_os_StatFs_getAvailableBlocks(statFs);
            }
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFileUtils", "getAvailableBytes", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0L;
        }
    }

    public static String getFileName(String str) {
        if (str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf > 0 && iLastIndexOf < str.length() - 1) {
            return str.substring(iLastIndexOf + 1);
        }
        return str;
    }

    public static void clearPath(String str) {
        String strRelease;
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            for (String str2 : file.list()) {
                String str3 = File.separator;
                if (str.endsWith(str3)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(str2);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(str3);
                    sb2.append(str2);
                    strRelease = StringBuilderCache.release(sb2);
                }
                File file2 = new File(strRelease);
                if (file2.isFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
                if (file2.isDirectory()) {
                    deletePath(strRelease);
                }
            }
        }
    }

    public static void deletePath(String str) {
        String strRelease;
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        if (file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return;
        }
        String[] list = file.list();
        if (list == null) {
            return;
        }
        for (String str2 : list) {
            if (str2 != null) {
                String str3 = File.separator;
                if (str.endsWith(str3)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(str2);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(str3);
                    sb2.append(str2);
                    strRelease = StringBuilderCache.release(sb2);
                }
                File file2 = new File(strRelease);
                if (file2.isFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
                if (file2.isDirectory()) {
                    deletePath(strRelease);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static long getFileSize(String str) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        File file = new File(str);
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    length += getFileSize(file2.getAbsolutePath());
                } catch (OutOfMemoryError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFileUtils", "gfisi", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return 0L;
                } catch (StackOverflowError e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ve.VEFileUtils", "gfisi", "java/lang/StackOverflowError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return 0L;
                }
            }
        }
        return length;
    }

    public static String readFileFirstLine(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(str));
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            String line = bufferedReader.readLine();
            bufferedReader.close();
            try {
                bufferedReader.close();
                return line;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ve.VEFileUtils", "readFileFirstLine", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return line;
            }
        } catch (Exception e3) {
            e = e3;
            bufferedReader2 = bufferedReader;
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFileUtils", "readFileFirstLine", "java/lang/Exception", ProfileManager.VERSION);
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                    return "";
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.ve.VEFileUtils", "readFileFirstLine", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    return "";
                }
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                    throw th;
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.ve.VEFileUtils", "readFileFirstLine", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static boolean copyFile(String str, String str2) {
        return copyFile(new File(str), new File(str2));
    }

    public static boolean renameFile(String str, String str2) {
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists()) {
            return false;
        }
        return file.renameTo(file2);
    }

    public static boolean inputStreamToFile(InputStream inputStream, String str) throws IOException {
        if (inputStream == null) {
            return false;
        }
        File file = new File(str);
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    return true;
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFileUtils", "inpstr1tfi", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void setPermissions(String str, int i) {
        Object[] objArr = {str, Integer.valueOf(i), -1, -1};
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02P1.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.FileUtils"), C02P1.LIZIZ(objArr)), null, C02P1.LIZJ(objArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEJavaCalls", "calsta3met", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean copyFile(java.io.File r11, java.io.File r12) throws java.lang.Throwable {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/io/IOException"
            java.lang.String r3 = "copfi"
            java.lang.String r2 = "c.s.a.ve.VEFileUtils"
            boolean r0 = r11.exists()
            r8 = 0
            if (r0 == 0) goto Lb1
            boolean r0 = r11.isFile()
            if (r0 == 0) goto Lb1
            boolean r0 = r12.isDirectory()
            if (r0 == 0) goto L1c
            return r8
        L1c:
            boolean r0 = r12.exists()
            if (r0 == 0) goto L25
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r12)
        L25:
            r0 = 2048(0x800, float:2.87E-42)
            r10 = 0
            byte[] r9 = new byte[r0]     // Catch: java.io.IOException -> L71 java.lang.Throwable -> La8
            java.io.BufferedInputStream r7 = new java.io.BufferedInputStream     // Catch: java.io.IOException -> L71 java.lang.Throwable -> La8
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.io.IOException -> L71 java.lang.Throwable -> La8
            r0.<init>(r11)     // Catch: java.io.IOException -> L71 java.lang.Throwable -> La8
            r7.<init>(r0)     // Catch: java.io.IOException -> L71 java.lang.Throwable -> La8
            java.io.BufferedOutputStream r6 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6d
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6d
            r0.<init>(r12)     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6d
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6d
        L3e:
            int r1 = r7.read(r9)     // Catch: java.lang.Throwable -> L65 java.io.IOException -> L67
            r0 = -1
            if (r1 != r0) goto L49
            r6.flush()     // Catch: java.lang.Throwable -> L65 java.io.IOException -> L67
            goto L4d
        L49:
            r6.write(r9, r8, r1)     // Catch: java.lang.Throwable -> L65 java.io.IOException -> L67
            goto L3e
        L4d:
            r7.close()     // Catch: java.io.IOException -> L51
            goto L58
        L51:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L58:
            r6.close()     // Catch: java.io.IOException -> L5c
            goto L63
        L5c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L63:
            r0 = 1
            return r0
        L65:
            r1 = move-exception
            goto L6b
        L67:
            r0 = move-exception
            goto L6f
        L69:
            r1 = move-exception
            r6 = r10
        L6b:
            r10 = r7
            goto L8f
        L6d:
            r0 = move-exception
            r6 = r10
        L6f:
            r10 = r7
            goto L73
        L71:
            r0 = move-exception
            r6 = r10
        L73:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L8c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L8c
            if (r10 == 0) goto L86
            r10.close()     // Catch: java.io.IOException -> L7f
            goto L86
        L7f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L86:
            if (r6 == 0) goto Lb1
            r6.close()     // Catch: java.io.IOException -> Laa
            return r8
        L8c:
            r1 = move-exception
            if (r10 == 0) goto L9a
        L8f:
            r10.close()     // Catch: java.io.IOException -> L93
            goto L9a
        L93:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L9a:
            if (r6 == 0) goto La9
            r6.close()     // Catch: java.io.IOException -> La0
            throw r1
        La0:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        La8:
            r1 = move-exception
        La9:
            throw r1
        Laa:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Lb1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VEFileUtils.copyFile(java.io.File, java.io.File):boolean");
    }

    public static void write(String str, String str2, boolean z) throws IOException {
        FileWriter fileWriter;
        FileWriter fileWriter2 = null;
        try {
            try {
                try {
                    File file = new File(str);
                    if (!file.exists()) {
                        file.getParentFile().mkdirs();
                        file.createNewFile();
                    }
                    fileWriter = new FileWriter(str, z);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFileUtils", "wr", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th) {
                th = th;
            }
            try {
                fileWriter.write(str2);
                fileWriter.close();
            } catch (IOException e3) {
                e = e3;
                fileWriter2 = fileWriter;
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFileUtils", "wr", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (fileWriter2 != null) {
                    fileWriter2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                fileWriter2 = fileWriter;
                CatcherTrace.reportThrowable(th, "c.s.a.ve.VEFileUtils", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                if (fileWriter2 != null) {
                    fileWriter2.close();
                }
            }
        } catch (Throwable th3) {
            if (fileWriter2 != null) {
                try {
                    fileWriter2.close();
                    throw th3;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.ve.VEFileUtils", "wr", "java/lang/Exception", ProfileManager.VERSION);
                    throw th3;
                }
            }
            throw th3;
        }
    }
}
