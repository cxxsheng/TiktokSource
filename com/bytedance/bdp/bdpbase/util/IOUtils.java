package com.bytedance.bdp.bdpbase.util;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringWriter;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedList;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* loaded from: classes30.dex */
public class IOUtils {
    public static String calculateMD5(File file) {
        return calculateMD5(file, 8192);
    }

    public static byte[] toByteArray(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copy(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static void clearDir(File file) {
        if (file != null && file.exists() && file.isDirectory()) {
            delete(file);
        }
    }

    public static void close(ZipFile zipFile) throws IOException {
        if (zipFile == null) {
            return;
        }
        try {
            zipFile.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "clo", "java/io/IOException", ProfileManager.VERSION);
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

    public static String getFileExtension(String str) {
        int iLastIndexOf;
        if (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(".")) <= 0) {
            return "";
        }
        return str.substring(iLastIndexOf);
    }

    public static File getFinalCanonicalFile(String str) {
        try {
            return new File(str).getCanonicalFile().getCanonicalFile();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "getFinalCanonicalFile", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean mkdir(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).mkdirs();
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
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "clo", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public static void delete(File file) {
        if (file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    delete(file2);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    /* JADX WARN: Finally extract failed */
    public static String fromInputStream(InputStream inputStream) {
        byte[] bArrObtainBytes = TmpBufPool.obtainBytes(8192);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i = inputStream.read(bArrObtainBytes);
                if (i != -1) {
                    byteArrayOutputStream.write(bArrObtainBytes, 0, i);
                } else {
                    String string = byteArrayOutputStream.toString("UTF-8");
                    TmpBufPool.recycleBytes(bArrObtainBytes);
                    return string;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "fromInputStream", "java/lang/Exception", ProfileManager.VERSION);
            TmpBufPool.recycleBytes(bArrObtainBytes);
            return "";
        } catch (Throwable th) {
            TmpBufPool.recycleBytes(bArrObtainBytes);
            throw th;
        }
    }

    public static long getDirSizeNonRecursive(File file) {
        long length = 0;
        if (file != null && file.exists() && file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                length += file2.length();
            }
        }
        return length;
    }

    public static long getFileNums(File file) {
        long j = 0;
        if (file != null && file.exists()) {
            if (file.isFile()) {
                return 1L;
            }
            LinkedList linkedList = new LinkedList();
            linkedList.add(file);
            while (linkedList.size() > 0) {
                File file2 = (File) linkedList.pollLast();
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        File[] fileArrListFiles = file2.listFiles();
                        if (fileArrListFiles != null) {
                            Collections.addAll(linkedList, fileArrListFiles);
                        }
                    } else {
                        j++;
                    }
                }
            }
        }
        return j;
    }

    public static boolean mkdirs(File file) throws InterruptedException {
        int i = 0;
        if (file == null || file.isFile()) {
            return false;
        }
        if (file.isDirectory()) {
            return true;
        }
        do {
            file.mkdirs();
            if (file.isDirectory()) {
                return true;
            }
            try {
                Thread.sleep(1L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "mkdirs", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
            i++;
        } while (i < 5);
        return file.isDirectory();
    }

    public static InputStream openStream(File file) {
        if (file.exists()) {
            try {
                return new BufferedInputStream(new FileInputStream(file), 8192);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "openStream", "java/io/IOException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static byte[] readBytes(String str) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists()) {
                try {
                    return readBytes(new FileInputStream(file));
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "reabyt1", "java/io/IOException", ProfileManager.VERSION);
                }
            }
        }
        return null;
    }

    public static String fileMd5(File file) throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArrObtainBytes = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                bArrObtainBytes = TmpBufPool.obtainBytes(8192);
                while (true) {
                    int i = fileInputStream.read(bArrObtainBytes);
                    if (i > 0) {
                        messageDigest.update(bArrObtainBytes, 0, i);
                    } else {
                        String strReplace = String.format("%32s", new BigInteger(1, messageDigest.digest()).toString(16)).replace(' ', '0');
                        TmpBufPool.recycleBytes(bArrObtainBytes);
                        close(fileInputStream);
                        return strReplace;
                    }
                }
            } catch (Throwable th) {
                th = th;
                TmpBufPool.recycleBytes(bArrObtainBytes);
                close(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    public static String fileSize(long j) {
        if (j <= 0) {
            return "0";
        }
        double d = j;
        int iLog10 = (int) (Math.log10(d) / Math.log10(1024.0d));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new DecimalFormat("#,##0.#").format(d / Math.pow(1024.0d, iLog10)));
        sb.append(" ");
        sb.append(new String[]{"B", "kB", "MB", "GB", "TB"}[iLog10]);
        return StringBuilderCache.release(sb);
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

    public static long getFileSize(File file) {
        long length = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(file);
            while (linkedList.size() > 0) {
                File file2 = (File) linkedList.pollLast();
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        File[] fileArrListFiles = file2.listFiles();
                        if (fileArrListFiles != null) {
                            Collections.addAll(linkedList, fileArrListFiles);
                        }
                    } else {
                        length += file2.length();
                    }
                }
            }
            return length;
        }
        return file.length();
    }

    public static String getSizeByUnit(double d) {
        if (d == 0.0d) {
            return "0K";
        }
        if (d >= 1048576.0d) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.format(Locale.getDefault(), "%.1f", Double.valueOf(d / 1048576.0d)));
            sb.append("M");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(String.format(Locale.getDefault(), "%.1f", Double.valueOf(d / 1024.0d)));
        sb2.append("K");
        return StringBuilderCache.release(sb2);
    }

    public static long getZipTrueSize(String str) throws Throwable {
        ZipFile zipFile;
        long size = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(str);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                size += enumerationEntries.nextElement().getSize();
            }
            close(zipFile);
            return size;
        } catch (IOException e2) {
            e = e2;
            zipFile2 = zipFile;
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "getZipTrueSize", "java/io/IOException", ProfileManager.VERSION);
            close(zipFile2);
            return size;
        } catch (Throwable th2) {
            th = th2;
            zipFile2 = zipFile;
            close(zipFile2);
            throw th;
        }
    }

    public static byte[] readBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArrObtainBytes = TmpBufPool.obtainBytes(8192);
        while (true) {
            try {
                int i = inputStream.read(bArrObtainBytes);
                if (i != -1) {
                    byteArrayOutputStream.write(bArrObtainBytes, 0, i);
                } else {
                    TmpBufPool.recycleBytes(bArrObtainBytes);
                    inputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (Throwable th) {
                TmpBufPool.recycleBytes(bArrObtainBytes);
                inputStream.close();
                throw th;
            }
        }
    }

    public static int copy(InputStream inputStream, OutputStream outputStream) {
        long jCopyLarge = copyLarge(inputStream, outputStream);
        if (jCopyLarge <= 2147483647L) {
            return (int) jCopyLarge;
        }
        return -1;
    }

    public static String readString(String str, String str2) {
        return StringUtils.newString(readBytes(str), str2);
    }

    public static void unZipFolder(String str, String str2) {
        unZipFolder(new FileInputStream(str), str2);
    }

    public static void copyFile(InputStream inputStream, OutputStream outputStream) {
        byte[] bArrObtainBytes = TmpBufPool.obtainBytes(8192);
        while (true) {
            try {
                int i = inputStream.read(bArrObtainBytes);
                if (i != -1) {
                    outputStream.write(bArrObtainBytes, 0, i);
                } else {
                    return;
                }
            } finally {
                TmpBufPool.recycleBytes(bArrObtainBytes);
            }
        }
    }

    public static long copyLarge(InputStream inputStream, OutputStream outputStream) {
        byte[] bArrObtainBytes = TmpBufPool.obtainBytes(8192);
        long j = 0;
        while (true) {
            try {
                int i = inputStream.read(bArrObtainBytes);
                if (i != -1) {
                    outputStream.write(bArrObtainBytes, 0, i);
                    j += i;
                } else {
                    return j;
                }
            } finally {
                TmpBufPool.recycleBytes(bArrObtainBytes);
            }
        }
    }

    public static String getFileName(File file, int i) {
        if (file == null) {
            return "";
        }
        if (i < 0) {
            i = UserPublishActiveness.INVALID_VALUE;
        }
        File parentFile = file;
        int i2 = 0;
        while (parentFile.getParentFile() != null) {
            parentFile = parentFile.getParentFile();
            i2++;
            if (i2 > i) {
                break;
            }
        }
        String strSubstring = file.getAbsolutePath().substring(parentFile.getAbsolutePath().length());
        if (!strSubstring.isEmpty() && strSubstring.charAt(0) == File.separatorChar) {
            return strSubstring.substring(1);
        }
        return strSubstring;
    }

    public static boolean isAssetsFileExist(Context context, String str) throws IOException {
        AssetManager assets = context.getAssets();
        boolean z = false;
        try {
            try {
                InputStream inputStreamOpen = assets.open(str);
                if (inputStreamOpen != null) {
                    z = true;
                }
                close(inputStreamOpen);
                return z;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "isAssetsFileExist", "java/io/IOException", ProfileManager.VERSION);
                close((Closeable) null);
                return false;
            }
        } catch (Throwable th) {
            close((Closeable) null);
            throw th;
        }
    }

    public static void writeBytesToFile(String str, byte[] bArr) throws IOException {
        if (bArr != null && bArr.length != 0) {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.bdp.uti.IOUtils", "writeBytesToFile", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    fileOutputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.bd.bdp.uti.IOUtils", "writeBytesToFile", "java/lang/Throwable", ProfileManager.VERSION);
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
    }

    public static String calculateMD5(File file, int i) throws NoSuchAlgorithmException, IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[i];
                while (true) {
                    try {
                        try {
                            int i2 = fileInputStream.read(bArr);
                            if (i2 > 0) {
                                messageDigest.update(bArr, 0, i2);
                            } else {
                                return String.format("%32s", new BigInteger(1, messageDigest.digest()).toString(16)).replace(' ', '0');
                            }
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "cal2md5", "java/io/IOException", ProfileManager.VERSION);
                            throw new RuntimeException("Unable to process MD5", e);
                        }
                    } finally {
                        close(fileInputStream);
                    }
                }
            } catch (FileNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.bdp.uti.IOUtils", "cal2md5", "java/io/FileNotFoundException", ProfileManager.VERSION);
                return null;
            }
        } catch (NoSuchAlgorithmException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.bdp.uti.IOUtils", "cal2md5", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0045: MOVE (r9 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:33882181), block:B:22:0x0045 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getStringFromAsset(android.content.Context r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "getStringFromAsset"
            java.lang.String r3 = "c.b.bd.bdp.uti.IOUtils"
            android.content.res.AssetManager r0 = r9.getAssets()
            r9 = 0
            java.io.InputStream r8 = r0.open(r10)     // Catch: java.io.IOException -> L3e java.lang.Throwable -> L47
            if (r8 == 0) goto L3d
            java.io.ByteArrayOutputStream r7 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L44
            r7.<init>()     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L44
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r0]     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L44
        L1c:
            int r1 = r8.read(r2)     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L44
            r0 = -1
            if (r1 == r0) goto L28
            r0 = 0
            r7.write(r2, r0, r1)     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L44
            goto L1c
        L28:
            java.lang.String r0 = "UTF-8"
            java.lang.String r1 = r7.toString(r0)     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L44
            r8.close()     // Catch: java.io.IOException -> L32
            goto L3a
        L32:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r1
        L3a:
            return r1
        L3b:
            r0 = move-exception
            goto L40
        L3d:
            return r9
        L3e:
            r0 = move-exception
            r8 = r9
        L40:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L44
            goto L56
        L44:
            r1 = move-exception
            r9 = r8
            goto L48
        L47:
            r1 = move-exception
        L48:
            if (r9 == 0) goto L55
            r9.close()     // Catch: java.io.IOException -> L4e
            throw r1
        L4e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L55:
            throw r1
        L56:
            if (r8 == 0) goto L63
            r8.close()     // Catch: java.io.IOException -> L5c
            return r9
        L5c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L63:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpbase.util.IOUtils.getStringFromAsset(android.content.Context, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0090 A[EXC_TOP_SPLITTER, PHI: r5 r6 r7 r12 r17
      0x0090: PHI (r5v2 java.io.FileOutputStream) = (r5v4 java.io.FileOutputStream), (r5v10 java.io.FileOutputStream) binds: [B:44:0x008e, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r6v1 java.nio.channels.FileChannel) = (r6v3 java.nio.channels.FileChannel), (r6v7 java.nio.channels.FileChannel) binds: [B:44:0x008e, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r7v1 'th' java.lang.Throwable) = (r7v3 'th' java.lang.Throwable), (r7v8 'th' java.lang.Throwable) binds: [B:44:0x008e, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r12v2 java.nio.channels.FileChannel) = (r12v4 java.nio.channels.FileChannel), (r12v12 java.nio.channels.FileChannel) binds: [B:44:0x008e, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r17v2 java.io.FileInputStream) = (r17v3 java.io.FileInputStream), (r17v8 java.io.FileInputStream) binds: [B:44:0x008e, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean copyFileByFileChannel(java.io.File r18, java.io.File r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpbase.util.IOUtils.copyFileByFileChannel(java.io.File, java.io.File):boolean");
    }

    public static boolean copyFolder(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        if (file.isDirectory()) {
            if (!file2.exists()) {
                file2.mkdirs();
            }
            for (String str : file.list()) {
                if (!copyFolder(new File(file, str), new File(file2, str))) {
                    return false;
                }
            }
            return true;
        }
        byte[] bArrObtainBytes = TmpBufPool.obtainBytes(8192);
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                while (true) {
                    try {
                        int i = fileInputStream2.read(bArrObtainBytes);
                        if (i > 0) {
                            fileOutputStream.write(bArrObtainBytes, 0, i);
                        } else {
                            TmpBufPool.recycleBytes(bArrObtainBytes);
                            close(fileInputStream2);
                            close(fileOutputStream);
                            return true;
                        }
                    } catch (IOException e) {
                        e = e;
                        fileInputStream = fileInputStream2;
                        try {
                            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "copyFolder", "java/io/IOException", ProfileManager.VERSION);
                            TmpBufPool.recycleBytes(bArrObtainBytes);
                            close(fileInputStream);
                            close(fileOutputStream);
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            TmpBufPool.recycleBytes(bArrObtainBytes);
                            close(fileInputStream);
                            close(fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        TmpBufPool.recycleBytes(bArrObtainBytes);
                        close(fileInputStream);
                        close(fileOutputStream);
                        throw th;
                    }
                }
            } catch (IOException e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void unZipFolder(InputStream inputStream, String str) throws Throwable {
        byte[] bArrObtainBytes = TmpBufPool.obtainBytes(8192);
        ZipInputStream zipInputStream = null;
        try {
            ZipInputStream zipInputStream2 = new ZipInputStream(inputStream);
            while (true) {
                try {
                    ZipEntry nextEntry = zipInputStream2.getNextEntry();
                    if (nextEntry != null) {
                        String name = nextEntry.getName();
                        if (!TextUtils.isEmpty(name) && !name.contains("../")) {
                            if (nextEntry.isDirectory()) {
                                String strSubstring = name.substring(0, name.length() - 1);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append(File.separator);
                                sb.append(strSubstring);
                                new File(StringBuilderCache.release(sb)).mkdirs();
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str);
                                sb2.append(File.separator);
                                sb2.append(name);
                                File file = new File(StringBuilderCache.release(sb2));
                                mkdirs(file.getParentFile());
                                if (file.exists()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                }
                                file.createNewFile();
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                    while (true) {
                                        try {
                                            int i = zipInputStream2.read(bArrObtainBytes);
                                            if (i == -1) {
                                                break;
                                            } else {
                                                fileOutputStream.write(bArrObtainBytes, 0, i);
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            zipInputStream = fileOutputStream;
                                            close(zipInputStream);
                                            throw th;
                                        }
                                    }
                                    fileOutputStream.flush();
                                    close(fileOutputStream);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        }
                    } else {
                        TmpBufPool.recycleBytes(bArrObtainBytes);
                        close(zipInputStream2);
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    zipInputStream = zipInputStream2;
                    TmpBufPool.recycleBytes(bArrObtainBytes);
                    close(zipInputStream);
                    throw th;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static boolean writeStringToFile(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            file.createNewFile();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
        bufferedWriter.write(str2);
        bufferedWriter.flush();
        bufferedWriter.close();
        return true;
    }

    public static void copyAssets(Context context, String str, String str2) {
        FileOutputStream fileOutputStream;
        InputStream inputStreamOpen;
        AssetManager assets = context.getAssets();
        InputStream inputStream = null;
        try {
            inputStreamOpen = assets.open(str);
            try {
                File file = new File(str2);
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
                fileOutputStream = new FileOutputStream(file);
            } catch (IOException e) {
                e = e;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
        } catch (IOException e2) {
            e = e2;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            copyFile(inputStreamOpen, fileOutputStream);
            close(inputStreamOpen);
        } catch (IOException e3) {
            e = e3;
            inputStream = inputStreamOpen;
            try {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "copyAssets", "java/io/IOException", ProfileManager.VERSION);
                close(inputStream);
                close(fileOutputStream);
            } catch (Throwable th3) {
                th = th3;
                close(inputStream);
                close(fileOutputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = inputStreamOpen;
            close(inputStream);
            close(fileOutputStream);
            throw th;
        }
        close(fileOutputStream);
    }

    public static int copyFile(File file, File file2, boolean z) {
        FileOutputStream fileOutputStream;
        mkdirs(file2.getParentFile());
        byte[] bArrObtainBytes = TmpBufPool.obtainBytes(8192);
        FileInputStream fileInputStream = null;
        try {
            try {
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    while (true) {
                        try {
                            int i = fileInputStream2.read(bArrObtainBytes);
                            if (i <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArrObtainBytes, 0, i);
                        } catch (FileNotFoundException e) {
                            e = e;
                            fileInputStream = fileInputStream2;
                            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "copfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
                            TmpBufPool.recycleBytes(bArrObtainBytes);
                            close(fileInputStream);
                            close(fileOutputStream);
                            return 1;
                        } catch (IOException e2) {
                            e = e2;
                            fileInputStream = fileInputStream2;
                            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "copfi", "java/io/IOException", ProfileManager.VERSION);
                            TmpBufPool.recycleBytes(bArrObtainBytes);
                            close(fileInputStream);
                            close(fileOutputStream);
                            return 2;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            TmpBufPool.recycleBytes(bArrObtainBytes);
                            close(fileInputStream);
                            close(fileOutputStream);
                            throw th;
                        }
                    }
                    if (z) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    TmpBufPool.recycleBytes(bArrObtainBytes);
                    close(fileInputStream2);
                    close(fileOutputStream);
                    return 0;
                } catch (FileNotFoundException e3) {
                    e = e3;
                    fileOutputStream = null;
                } catch (IOException e4) {
                    e = e4;
                    fileOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException e5) {
            e = e5;
            fileOutputStream = null;
        } catch (IOException e6) {
            e = e6;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static StringWriter readStringWriter(String str, String str2, StringWriter stringWriter, boolean z) {
        if (TextUtils.isEmpty(str)) {
            if (z || stringWriter == null) {
                return new StringWriter();
            }
            return stringWriter;
        }
        return readStringWriter(new File(str), str2, stringWriter, z);
    }

    public static StringWriter readStringWriter(File file, String str, StringWriter stringWriter, boolean z) throws IOException {
        if (!file.exists()) {
            if (z || stringWriter == null) {
                return new StringWriter();
            }
            return stringWriter;
        }
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), str);
            int length = (int) file.length();
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader, Math.max(1, Math.min(length, 8192)));
            if (stringWriter == null) {
                stringWriter = new StringWriter(length);
            }
            char[] cArrObtainChars = TmpBufPool.obtainChars(2048);
            while (true) {
                try {
                    int i = bufferedReader.read(cArrObtainChars);
                    if (i != -1) {
                        stringWriter.write(cArrObtainChars, 0, i);
                    } else {
                        stringWriter.flush();
                        return stringWriter;
                    }
                } finally {
                    TmpBufPool.recycleChars(cArrObtainChars);
                    bufferedReader.close();
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.IOUtils", "readStringWriter", "java/io/IOException", ProfileManager.VERSION);
            if (z || stringWriter == null) {
                return new StringWriter();
            }
            return stringWriter;
        }
    }
}
