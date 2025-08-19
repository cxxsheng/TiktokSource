package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipInputStream;

/* loaded from: classes3.dex */
public class ZipUtil {
    public static File b(String str) {
        a(str);
        return new File(str);
    }

    public static File c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return b(str);
    }

    public static void a(String str) {
        if (!TextUtils.isEmpty(str) && e(str)) {
            throw new IllegalArgumentException("path is not a standard path");
        }
    }

    public static boolean b(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!a(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            return false;
        }
    }

    public static void c(File file) {
        if (file != null && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            LogsUtil.e("ZipUtil", "delete file error");
        }
    }

    public static String d(String str) {
        int iLastIndexOf;
        if (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf(File.separator)) != -1) {
            return str.substring(iLastIndexOf + 1);
        }
        return str;
    }

    public static void d(File file) {
        if (file != null && !file.exists() && !file.mkdirs()) {
            LogsUtil.e("ZipUtil", "mkdirs error , files exists or IOException.");
        }
    }

    public static void e(File file) {
        if (file == null) {
            return;
        }
        if (file.isFile()) {
            c(file);
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    e(file2);
                }
                c(file);
                return;
            }
            c(file);
        }
    }

    public static boolean a(File file) {
        if (file != null) {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return true;
                }
                return false;
            }
            if (file.mkdirs()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.contains("../") && !str.contains("..\\") && !str.contains("..") && !str.contains("./") && !str.contains(".\\.\\") && !str.contains("%00")) {
            return false;
        }
        return true;
    }

    public static boolean a(List<File> list) {
        try {
            Iterator<File> it = list.iterator();
            while (it.hasNext()) {
                e(it.next());
            }
            return true;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unzip fail delete file failed");
            sb.append(e.getMessage());
            LogsUtil.e("ZipUtil", StringBuilderCache.release(sb));
            return false;
        }
    }

    public static boolean unZip(String str, String str2, boolean z) {
        return unZip(str, str2, 104857600L, 100, z);
    }

    public static List<File> unZipNew(String str, String str2, boolean z) {
        return unZipNew(str, str2, 104857600L, 100, z);
    }

    public static void a(FileInputStream fileInputStream, BufferedOutputStream bufferedOutputStream, ZipInputStream zipInputStream, FileOutputStream fileOutputStream) throws IOException {
        IOUtil.closeSecure((InputStream) fileInputStream);
        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
        IOUtil.closeSecure((InputStream) zipInputStream);
        IOUtil.closeSecure((OutputStream) fileOutputStream);
    }

    public static boolean a(String str, String str2, long j, int i) throws SecurityCommonException {
        if (!TextUtils.isEmpty(str) && !e(str)) {
            if (!TextUtils.isEmpty(str2) && !e(str2)) {
                if (a(str, j, i, false)) {
                    return true;
                }
                LogsUtil.e("ZipUtil", "zip file contains valid chars or too many files");
                throw new SecurityCommonException("unsecure zipfile!");
            }
            LogsUtil.e("ZipUtil", "target directory is not valid");
            return false;
        }
        LogsUtil.e("ZipUtil", "zip file is not valid");
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        com.huawei.secure.android.common.util.LogsUtil.e("ZipUtil", "File name is invalid or too many files or too big");
     */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(java.lang.String r18, long r19, int r21, boolean r22) throws java.io.IOException {
        /*
            java.lang.String r5 = "close zipFile IOException "
            java.lang.String r4 = "ZipUtil"
            r17 = 0
            r16 = 0
            r8 = r18
            if (r22 != 0) goto Ld
            goto L2c
        Ld:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            java.lang.String r0 = "not a utf8 zip file, use gbk open zip file : "
            r1.append(r0)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            r1.append(r8)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            com.huawei.secure.android.common.util.LogsUtil.i(r4, r0)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            java.util.zip.ZipFile r1 = new java.util.zip.ZipFile     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            java.lang.String r0 = "GBK"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            r1.<init>(r8, r0)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            goto L31
        L2c:
            java.util.zip.ZipFile r1 = new java.util.zip.ZipFile     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            r1.<init>(r8)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
        L31:
            r17 = r1
            java.util.Enumeration r15 = r1.entries()     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            r9 = 1
            r13 = 0
            r7 = 0
            r12 = 1
        L3c:
            boolean r0 = r15.hasMoreElements()     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            if (r0 == 0) goto L9d
            r10 = r21
            r2 = r19
            java.lang.Object r6 = r15.nextElement()     // Catch: java.lang.IllegalArgumentException -> L73 java.io.IOException -> La3 java.lang.Throwable -> Lc5
            java.util.zip.ZipEntry r6 = (java.util.zip.ZipEntry) r6     // Catch: java.lang.IllegalArgumentException -> L73 java.io.IOException -> La3 java.lang.Throwable -> Lc5
            long r0 = r6.getSize()     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            long r13 = r13 + r0
            int r7 = r7 + 1
            java.lang.String r0 = r6.getName()     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            boolean r0 = e(r0)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            if (r0 != 0) goto L6d
            if (r7 >= r10) goto L6d
            int r0 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r0 > 0) goto L6d
            long r10 = r6.getSize()     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            r1 = -1
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 != 0) goto L3c
        L6d:
            java.lang.String r0 = "File name is invalid or too many files or too big"
            com.huawei.secure.android.common.util.LogsUtil.e(r4, r0)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            goto L9f
        L73:
            r6 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            java.lang.String r0 = "not a utf8 zip file, IllegalArgumentException : "
            r1.append(r0)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            java.lang.String r0 = r6.getMessage()     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            r1.append(r0)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            com.huawei.secure.android.common.util.LogsUtil.i(r4, r0)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            r0 = 24
            if (r1 < r0) goto L96
            boolean r12 = a(r8, r2, r10, r9)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            goto L9d
        L96:
            java.lang.String r0 = "File is not a utf8 zip file and Build.VERSION_CODES < 24"
            com.huawei.secure.android.common.util.LogsUtil.e(r4, r0)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc5
            r12 = 0
            goto L3c
        L9d:
            r16 = r12
        L9f:
            r17.close()     // Catch: java.io.IOException -> Lc1
            return r16
        La3:
            r2 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "not a valid zip file, IOException : "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = r2.getMessage()     // Catch: java.lang.Throwable -> Lc5
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc5
            com.huawei.secure.android.common.util.LogsUtil.e(r4, r0)     // Catch: java.lang.Throwable -> Lc5
            if (r17 == 0) goto Lc4
            r17.close()     // Catch: java.io.IOException -> Lc1
            return r16
        Lc1:
            com.huawei.secure.android.common.util.LogsUtil.e(r4, r5)
        Lc4:
            return r16
        Lc5:
            r0 = move-exception
            if (r17 == 0) goto Lcf
            r17.close()     // Catch: java.io.IOException -> Lcc
            throw r0
        Lcc:
            com.huawei.secure.android.common.util.LogsUtil.e(r4, r5)
        Lcf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.util.ZipUtil.a(java.lang.String, long, int, boolean):boolean");
    }

    public static List<File> unZipNew(String str, String str2, long j, int i, boolean z) {
        if (!a(str, str2, j, i)) {
            return null;
        }
        String str3 = File.separator;
        if (str2.endsWith(str3) && str2.length() > str3.length()) {
            str2 = str2.substring(0, str2.length() - str3.length());
        }
        return a(c(str), c(str2), j, z, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x013d, code lost:
    
        com.huawei.secure.android.common.util.IOUtil.closeSecure(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0140, code lost:
    
        if (r8 != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0142, code lost:
    
        a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0145, code lost:
    
        return r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0176  */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<java.io.File> a(java.io.File r16, java.io.File r17, long r18, boolean r20, boolean r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.util.ZipUtil.a(java.io.File, java.io.File, long, boolean, boolean):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0137  */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.io.BufferedOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean unZip(java.lang.String r16, java.lang.String r17, long r18, int r20, boolean r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.util.ZipUtil.unZip(java.lang.String, java.lang.String, long, int, boolean):boolean");
    }
}
