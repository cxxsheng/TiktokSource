package com.bytedance.pangle.util;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public final class g {
    public static String a = null;
    public static String b = null;
    public static int c = 8192;

    public static void a(ZipFile zipFile) throws IOException {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void a(String str) {
        a(new File(str));
    }

    public static String b(Context context) {
        File parentFile;
        if (b == null && (parentFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getParentFile()) != null) {
            try {
                b = parentFile.getCanonicalPath();
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return b;
    }

    public static void a(File file) {
        File[] fileArrListFiles;
        if (file != null && file.exists()) {
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    a(file2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static String a(Context context) {
        File parentFile;
        if (a == null && (parentFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getParentFile()) != null) {
            a = parentFile.getAbsolutePath();
        }
        return a;
    }

    public static void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream == null) {
            return;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        try {
            byte[] bArr = new byte[1048576];
            while (true) {
                int i = bufferedInputStream.read(bArr);
                if (i != -1) {
                    bufferedOutputStream.write(bArr, 0, i);
                } else {
                    bufferedOutputStream.flush();
                    return;
                }
            }
        } finally {
            bufferedInputStream.close();
            bufferedOutputStream.close();
        }
    }

    public static void a(String str, String str2) throws Exception {
        File file = new File(str);
        File file2 = new File(str2);
        if (file.exists()) {
            if (file.isDirectory()) {
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (file2.isDirectory()) {
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                        for (File file3 : fileArrListFiles) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(file2);
                            sb.append(File.separator);
                            sb.append(file3.getName());
                            String strRelease = StringBuilderCache.release(sb);
                            if (file3.isDirectory()) {
                                a(file3.getAbsolutePath(), strRelease);
                            } else if (!new File(strRelease).exists()) {
                                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file3));
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(strRelease));
                                byte[] bArr = new byte[c];
                                while (true) {
                                    int i = bufferedInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        bufferedOutputStream.write(bArr, 0, i);
                                    }
                                }
                                bufferedOutputStream.close();
                                bufferedInputStream.close();
                            }
                        }
                        return;
                    }
                    return;
                }
                throw new Exception("目标文件夹不是目录");
            }
            throw new Exception("源文件夹不是目录");
        }
        throw new Exception("文件夹不存在");
    }

    public static void a(RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2, long j, long j2, String str) throws IOException {
        byte[] bArr;
        long j3 = 0;
        if (j >= 0 && j2 >= 0 && j <= j2) {
            if (j == j2) {
                return;
            }
            randomAccessFile.seek(j);
            long j4 = j2 - j;
            int i = c;
            if (j4 < i) {
                bArr = new byte[(int) j4];
            } else {
                bArr = new byte[i];
            }
            while (true) {
                int i2 = randomAccessFile.read(bArr);
                if (i2 != -1) {
                    randomAccessFile2.write(bArr, 0, i2);
                    j3 += i2;
                    if (j3 != j4) {
                        if (bArr.length + j3 > j4) {
                            bArr = new byte[(int) (j4 - j3)];
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        } else {
            throw new IOException("invalid offsets  ".concat(String.valueOf(str)));
        }
    }
}
