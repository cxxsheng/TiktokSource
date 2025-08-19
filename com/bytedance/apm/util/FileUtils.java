package com.bytedance.apm.util;

import O.O;
import X.C0HPT;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.util.zip.CRC32;
import java.util.zip.CheckedOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: classes3.dex */
public class FileUtils {
    public static final String TAG = "FileUtils";

    public static String getFileNameWithoutSuffix(File file) {
        String[] strArrSplit = file.getName().split("\\.");
        if (strArrSplit.length > 1) {
            return strArrSplit[strArrSplit.length - 2];
        }
        return "";
    }

    public static File getExternalRootDir(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = null;
        if (context == null) {
            return null;
        }
        try {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
            do {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getParentFile();
            } while (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath().contains("/Android"));
            return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.FileUtils", "getExternalRootDir", "java/lang/Throwable", ProfileManager.VERSION);
            return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        }
    }

    public static long getSize(File file) {
        long size = -1;
        if (!file.exists()) {
            return -1L;
        }
        if (file.isFile()) {
            return file.length();
        }
        if (file.isDirectory()) {
            size = 0;
            for (File file2 : file.listFiles()) {
                size += getSize(file2);
            }
        }
        return size;
    }

    public static void removeDir(String str) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                for (int i = 0; i < length; i++) {
                    if (fileArrListFiles[i].isDirectory()) {
                        removeDir(fileArrListFiles[i].getAbsolutePath());
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static String getFormatSize(double d) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(d);
            sb.append("Byte(s)");
            return StringBuilderCache.release(sb);
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            BigDecimal bigDecimal = new BigDecimal(Double.toString(d2));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(bigDecimal.setScale(2, 4).toPlainString());
            sb2.append("KB");
            return StringBuilderCache.release(sb2);
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            BigDecimal bigDecimal2 = new BigDecimal(Double.toString(d3));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(bigDecimal2.setScale(2, 4).toPlainString());
            sb3.append("MB");
            return StringBuilderCache.release(sb3);
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            BigDecimal bigDecimal3 = new BigDecimal(Double.toString(d4));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(bigDecimal3.setScale(2, 4).toPlainString());
            sb4.append("GB");
            return StringBuilderCache.release(sb4);
        }
        BigDecimal bigDecimal4 = new BigDecimal(d5);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(bigDecimal4.setScale(2, 4).toPlainString());
        sb5.append("TB");
        return StringBuilderCache.release(sb5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable, java.io.FileOutputStream, java.io.OutputStream] */
    public static void compress(String str, String... strArr) throws Throwable {
        CheckedOutputStream checkedOutputStream;
        Closeable closeable;
        try {
            try {
                str = new FileOutputStream(new File((String) str));
                try {
                    checkedOutputStream = new CheckedOutputStream(str, new CRC32());
                } catch (Exception e) {
                    e = e;
                } catch (Throwable th) {
                    th = th;
                    checkedOutputStream = null;
                    closeable = null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th3) {
            th = th3;
            checkedOutputStream = null;
            str = 0;
            closeable = null;
        }
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(checkedOutputStream);
            try {
                for (String str2 : strArr) {
                    File file = new File(str2);
                    if (file.exists()) {
                        compress(file, zipOutputStream, "");
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str2);
                        sb.append("not exist！");
                        throw new RuntimeException(StringBuilderCache.release(sb));
                    }
                }
                C0HPT.LIZ(zipOutputStream);
                C0HPT.LIZ(checkedOutputStream);
                C0HPT.LIZ(str);
            } catch (Exception e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.FileUtils", "com3", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th4) {
            th = th4;
            closeable = null;
            C0HPT.LIZ(closeable);
            C0HPT.LIZ(checkedOutputStream);
            C0HPT.LIZ(str);
            throw th;
        }
    }

    public static void compressDirectory(File file, ZipOutputStream zipOutputStream, String str) {
        File[] fileArrListFiles;
        if (file != null && file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                compress(file2, zipOutputStream, str);
            }
        }
    }

    public static boolean copyFile(String str, String str2, String str3) throws Throwable {
        FileInputStream fileInputStream;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return false;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            boolean zSaveInputStream = saveInputStream(fileInputStream, str2, str3);
            C0HPT.LIZ(fileInputStream);
            return zSaveInputStream;
        } catch (Exception e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.FileUtils", "copfi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C0HPT.LIZ(fileInputStream2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            C0HPT.LIZ(fileInputStream2);
            throw th;
        }
    }

    public static void compress(File file, ZipOutputStream zipOutputStream, String str) throws Throwable {
        if (file.isDirectory()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(file.getName());
            sb.append(File.separator);
            compressDirectory(file, zipOutputStream, StringBuilderCache.release(sb));
            return;
        }
        PrintStream printStream = System.out;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("compress：");
        sb2.append(str);
        sb2.append(file.getName());
        printStream.println(StringBuilderCache.release(sb2));
        compressFile(file, zipOutputStream, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.BufferedInputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static void compressFile(File file, ZipOutputStream zipOutputStream, String str) throws Throwable {
        FileInputStream fileInputStream;
        ?? bufferedInputStream;
        if (!file.exists()) {
            return;
        }
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                bufferedInputStream = new BufferedInputStream(fileInputStream);
                try {
                    new StringBuilder();
                    zipOutputStream.putNextEntry(new ZipEntry(O.C(str, file.getName())));
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = bufferedInputStream.read(bArr, 0, 8192);
                        if (i != -1) {
                            zipOutputStream.write(bArr, 0, i);
                        } else {
                            C0HPT.LIZ(bufferedInputStream);
                            C0HPT.LIZ(fileInputStream);
                            return;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    fileInputStream2 = fileInputStream;
                    bufferedInputStream = bufferedInputStream;
                    try {
                        CatcherTrace.reportThrowable(e, "c.b.apm.uti.FileUtils", "compressFile", "java/lang/Exception", ProfileManager.VERSION);
                        throw new RuntimeException(e);
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        fileInputStream2 = bufferedInputStream;
                        C0HPT.LIZ(fileInputStream2);
                        C0HPT.LIZ(fileInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = bufferedInputStream;
                    C0HPT.LIZ(fileInputStream2);
                    C0HPT.LIZ(fileInputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                bufferedInputStream = 0;
            } catch (Throwable th3) {
                th = th3;
                C0HPT.LIZ(fileInputStream2);
                C0HPT.LIZ(fileInputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            bufferedInputStream = 0;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    public static boolean saveInputStream(InputStream inputStream, String str, String str2) throws Throwable {
        if (inputStream == null) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists() && !file.mkdirs()) {
                    C0HPT.LIZ(inputStream);
                    return false;
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file, str2));
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream2.write(bArr, 0, i);
                        } else {
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            inputStream.close();
                            C0HPT.LIZ(inputStream);
                            return true;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    CatcherTrace.reportThrowable(e, "c.b.apm.uti.FileUtils", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                    C0HPT.LIZ(fileOutputStream);
                    C0HPT.LIZ(inputStream);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    C0HPT.LIZ(fileOutputStream);
                    C0HPT.LIZ(inputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
