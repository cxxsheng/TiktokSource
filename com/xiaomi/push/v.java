package com.xiaomi.push;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.util.Date;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: classes3.dex */
public class v {
    public static final String[] a = {"jpg", "png", "bmp", "gif", LiveAudienceAvatarConfig.V2};

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static byte[] a(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.finish();
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Exception unused) {
            return bArr;
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0062: MOVE (r5 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:17170530), block:B:21:0x0062 */
    public static String a(File file) throws Throwable {
        InputStreamReader inputStreamReader;
        Closeable closeable;
        StringWriter stringWriter = new StringWriter();
        Closeable closeable2 = null;
        try {
            try {
                inputStreamReader = new InputStreamReader(new BufferedInputStream(new FileInputStream(file)));
                try {
                    char[] cArr = new char[2048];
                    while (true) {
                        int i = inputStreamReader.read(cArr);
                        if (i != -1) {
                            stringWriter.write(cArr, 0, i);
                        } else {
                            String string = stringWriter.toString();
                            a(inputStreamReader);
                            a(stringWriter);
                            return string;
                        }
                    }
                } catch (IOException e) {
                    e = e;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("read file :");
                    sb.append(file.getAbsolutePath());
                    sb.append(" failure :");
                    sb.append(e.getMessage());
                    com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
                    a(inputStreamReader);
                    a(stringWriter);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                a(closeable2);
                a(stringWriter);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            inputStreamReader = null;
        } catch (Throwable th2) {
            th = th2;
            a(closeable2);
            a(stringWriter);
            throw th;
        }
    }

    public static byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            try {
                try {
                    int i = inputStream.read(bArr, 0, 8192);
                    if (i > 0) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        return byteArrayOutputStream.toByteArray();
                    }
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    a((Closeable) inputStream);
                    a(byteArrayOutputStream);
                    return null;
                }
            } finally {
                a((Closeable) inputStream);
                a(byteArrayOutputStream);
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1844a(File file) {
        try {
            if (file.isDirectory()) {
                return false;
            }
            if (file.exists()) {
                return true;
            }
            File parentFile = file.getParentFile();
            if (!parentFile.exists() && !parentFile.mkdirs()) {
                return false;
            }
            return file.createNewFile();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static void a(File file, File file2) throws Throwable {
        ZipOutputStream zipOutputStream;
        ZipOutputStream zipOutputStream2 = null;
        try {
            try {
                zipOutputStream = new ZipOutputStream(new FileOutputStream(file, false));
            } catch (Throwable th) {
                th = th;
            }
        } catch (FileNotFoundException unused) {
            a(zipOutputStream2);
        } catch (IOException e) {
            e = e;
        }
        try {
            a(zipOutputStream, file2, null, null);
            a(zipOutputStream);
        } catch (FileNotFoundException unused2) {
            zipOutputStream2 = zipOutputStream;
            a(zipOutputStream2);
        } catch (IOException e2) {
            e = e2;
            zipOutputStream2 = zipOutputStream;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("zip file failure + ");
            sb.append(e.getMessage());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            a(zipOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            zipOutputStream2 = zipOutputStream;
            a(zipOutputStream2);
            throw th;
        }
    }

    public static void b(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        if (file.getAbsolutePath().equals(file2.getAbsolutePath())) {
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            fileOutputStream = new FileOutputStream(file2);
        } catch (Throwable th) {
            th = th;
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i >= 0) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    fileOutputStream.close();
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream.close();
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th;
        }
    }

    public static void a(File file, String str) throws Throwable {
        BufferedWriter bufferedWriter;
        if (!file.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mkdir ");
            sb.append(file.getAbsolutePath());
            com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
            file.getParentFile().mkdirs();
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            bufferedWriter.write(str);
            a(bufferedWriter);
        } catch (IOException e2) {
            e = e2;
            bufferedWriter2 = bufferedWriter;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("write file :");
            sb2.append(file.getAbsolutePath());
            sb2.append(" failure :");
            sb2.append(e.getMessage());
            com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb2));
            a(bufferedWriter2);
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            a(bufferedWriter2);
            throw th;
        }
    }

    public static void a(ZipOutputStream zipOutputStream, File file, String str, FileFilter fileFilter) throws Throwable {
        File[] fileArrListFiles;
        String strRelease = "";
        if (str == null) {
            str = "";
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                if (file.isDirectory()) {
                    if (fileFilter == null) {
                        fileArrListFiles = file.listFiles();
                    } else {
                        fileArrListFiles = file.listFiles(fileFilter);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    String str2 = File.separator;
                    sb.append(str2);
                    zipOutputStream.putNextEntry(new ZipEntry(StringBuilderCache.release(sb)));
                    if (!TextUtils.isEmpty(str)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(str2);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    for (int i = 0; i < fileArrListFiles.length; i++) {
                        File file2 = fileArrListFiles[i];
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append(fileArrListFiles[i].getName());
                        a(zipOutputStream, file2, StringBuilderCache.release(sb3), null);
                    }
                    File[] fileArrListFiles2 = file.listFiles(new FileFilter() { // from class: com.xiaomi.push.v.1
                        @Override // java.io.FileFilter
                        public boolean accept(File file3) {
                            return file3.isDirectory();
                        }
                    });
                    if (fileArrListFiles2 != null) {
                        for (File file3 : fileArrListFiles2) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strRelease);
                            sb4.append(File.separator);
                            sb4.append(file3.getName());
                            a(zipOutputStream, file3, StringBuilderCache.release(sb4), fileFilter);
                        }
                    }
                } else {
                    if (!TextUtils.isEmpty(str)) {
                        zipOutputStream.putNextEntry(new ZipEntry(str));
                    } else {
                        Date date = new Date();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(String.valueOf(date.getTime()));
                        sb5.append(".txt");
                        zipOutputStream.putNextEntry(new ZipEntry(StringBuilderCache.release(sb5)));
                    }
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i2 = fileInputStream2.read(bArr);
                            if (i2 == -1) {
                                break;
                            } else {
                                zipOutputStream.write(bArr, 0, i2);
                            }
                        }
                        fileInputStream = fileInputStream2;
                    } catch (IOException e) {
                        e = e;
                        fileInputStream = fileInputStream2;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("zipFiction failed with exception:");
                        sb6.append(e.toString());
                        com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb6));
                        a((Closeable) fileInputStream);
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        a((Closeable) fileInputStream);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        a((Closeable) fileInputStream);
    }
}
