package com.xiaomi.push.service;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes3.dex */
public class ae {
    public static long a;

    /* renamed from: a, reason: collision with other field name */
    public static boolean f1011a;
    public static long b;

    public static void a(File[] fileArr) {
        if (fileArr != null) {
            try {
                if (fileArr.length > 1) {
                    Arrays.sort(fileArr, new Comparator<File>() { // from class: com.xiaomi.push.service.ae.1
                        @Override // java.util.Comparator
                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                        public int compare(File file, File file2) {
                            if (file == file2) {
                                return 0;
                            }
                            if (file == null) {
                                return 1;
                            }
                            if (file2 == null) {
                                return -1;
                            }
                            long jLastModified = file.lastModified() - file2.lastModified();
                            if (jLastModified == 0) {
                                return 0;
                            }
                            if (jLastModified < 0) {
                                return 1;
                            }
                            return -1;
                        }
                    });
                }
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Sort pic cache error: ");
                sb.append(th);
                com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
            }
        }
    }

    public static String a(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getPath());
        sb.append(File.separator);
        sb.append("mipush_icon");
        return StringBuilderCache.release(sb);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static synchronized void m1755a(Context context) {
        File file;
        long jLastModified;
        b(context);
        if (a < 62914560 && System.currentTimeMillis() - b < 1209600000) {
            return;
        }
        try {
            file = new File(a(context));
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Clear pic cache error: ");
            sb.append(th);
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
        }
        if (!file.exists()) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("The pic cache dir do not exists.");
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            a(fileArrListFiles);
            long length = a;
            int length2 = fileArrListFiles.length - 1;
            while (true) {
                if (length2 >= 0) {
                    File file2 = fileArrListFiles[length2];
                    if (file2 != null) {
                        if (length <= 31457280 && System.currentTimeMillis() - file2.lastModified() <= 864000000) {
                            jLastModified = file2.lastModified();
                            break;
                        } else {
                            length -= file2.length();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                    }
                    length2--;
                } else {
                    jLastModified = 0;
                    break;
                }
            }
            a = Math.max(length, 0L);
            b = jLastModified;
        } else {
            com.xiaomi.channel.commonutils.logger.b.m1119a("The pic cache file list is null.");
        }
    }

    public static synchronized void b(Context context) {
        String str;
        File file;
        if (f1011a) {
            return;
        }
        a = 0L;
        b = 0L;
        try {
            file = new File(a(context));
        } catch (Throwable th) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Init pic cache error: ");
                sb.append(th);
                com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
                f1011a = true;
                str = "Init pic cache finish.";
            } finally {
                f1011a = true;
                com.xiaomi.channel.commonutils.logger.b.b("Init pic cache finish.");
            }
        }
        if (!file.exists()) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                a += file2.length();
                long j = b;
                if (j <= 0) {
                    b = file2.lastModified();
                } else {
                    b = Math.min(j, file2.lastModified());
                }
            }
        }
        f1011a = true;
        str = "Init pic cache finish.";
        com.xiaomi.channel.commonutils.logger.b.b(str);
    }

    public static class a {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public byte[] f1012a;

        public a(byte[] bArr, int i) {
            this.f1012a = bArr;
            this.a = i;
        }
    }

    public static class b {
        public long a;

        /* renamed from: a, reason: collision with other field name */
        public Bitmap f1013a;

        public b(Bitmap bitmap, long j) {
            this.f1013a = bitmap;
            this.a = j;
        }
    }

    public static int a(Context context, InputStream inputStream) {
        int i;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStream, null, options);
        if (options.outWidth != -1 && options.outHeight != -1) {
            int iRound = Math.round((context.getResources().getDisplayMetrics().densityDpi / 160.0f) * 48.0f);
            int i2 = options.outWidth;
            if (i2 <= iRound || (i = options.outHeight) <= iRound) {
                return 1;
            }
            return Math.min(i2 / iRound, i / iRound);
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("decode dimension failed for bitmap.");
        return 1;
    }

    public static Bitmap a(Context context, String str) {
        InputStream inputStreamOpenInputStream;
        InputStream inputStreamOpenInputStream2;
        Uri uri = Uri.parse(str);
        InputStream inputStream = null;
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        } catch (IOException e) {
            e = e;
            inputStreamOpenInputStream2 = null;
            inputStreamOpenInputStream = null;
        } catch (Throwable th) {
            th = th;
            inputStreamOpenInputStream = null;
        }
        try {
            int iA = a(context, inputStreamOpenInputStream);
            inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
            try {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = iA;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream2, null, options);
                    com.xiaomi.push.v.a((Closeable) inputStreamOpenInputStream2);
                    com.xiaomi.push.v.a((Closeable) inputStreamOpenInputStream);
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                } catch (IOException e2) {
                    e = e2;
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    com.xiaomi.push.v.a((Closeable) inputStreamOpenInputStream2);
                    com.xiaomi.push.v.a((Closeable) inputStreamOpenInputStream);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamOpenInputStream2;
                com.xiaomi.push.v.a((Closeable) inputStream);
                com.xiaomi.push.v.a((Closeable) inputStreamOpenInputStream);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            inputStreamOpenInputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            com.xiaomi.push.v.a((Closeable) inputStream);
            com.xiaomi.push.v.a((Closeable) inputStreamOpenInputStream);
            throw th;
        }
    }

    public static synchronized Bitmap b(Context context, String str) {
        Bitmap bitmap;
        File file;
        FileInputStream fileInputStream = null;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
        try {
            file = new File(a(context), com.xiaomi.push.ba.a(str));
        } catch (Throwable th) {
            th = th;
            bitmap = null;
        }
        if (!file.exists()) {
            return null;
        }
        if (System.currentTimeMillis() - file.lastModified() > 1209600000) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("The pic cache has expired.");
            return null;
        }
        FileInputStream fileInputStream2 = new FileInputStream(file);
        try {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream2);
            file.setLastModified(System.currentTimeMillis());
            com.xiaomi.push.v.a((Closeable) fileInputStream2);
        } catch (Throwable th2) {
            th = th2;
            bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
            fileInputStream = fileInputStream2;
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Load bmp from cache error: ");
                sb.append(th);
                com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
                com.xiaomi.push.v.a((Closeable) fileInputStream);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = bitmap;
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
            } finally {
                com.xiaomi.push.v.a((Closeable) fileInputStream);
            }
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00f5: MOVE (r5 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:34078965), block:B:52:0x00f5 */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f0 A[PHI: r4
      0x00f0: PHI (r4v5 java.net.HttpURLConnection) = (r4v4 java.net.HttpURLConnection), (r4v6 java.net.HttpURLConnection) binds: [B:43:0x00d3, B:48:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.xiaomi.push.service.ae.a a(java.lang.String r11, boolean r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.ae.a(java.lang.String, boolean):com.xiaomi.push.service.ae$a");
    }

    public static void a(Context context, byte[] bArr, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        File file;
        BufferedOutputStream bufferedOutputStream;
        if (bArr == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("cannot save small icon cause bitmap is null");
            return;
        }
        m1755a(context);
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            File file2 = new File(a(context));
            if (!file2.exists()) {
                file2.mkdirs();
            }
            file = new File(file2, com.xiaomi.push.ba.a(str));
            if (!file.exists()) {
                file.createNewFile();
            }
            fileOutputStream = new FileOutputStream(file);
            try {
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            bufferedOutputStream.write(bArr);
            bufferedOutputStream.flush();
            a += file.length();
            long j = b;
            if (j <= 0) {
                b = file.lastModified();
            } else {
                b = Math.min(j, file.lastModified());
            }
            com.xiaomi.push.v.a(bufferedOutputStream);
        } catch (Exception e3) {
            e = e3;
            bufferedOutputStream2 = bufferedOutputStream;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Save pic error: ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
            com.xiaomi.push.v.a(bufferedOutputStream2);
            com.xiaomi.push.v.a(fileOutputStream);
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            com.xiaomi.push.v.a(bufferedOutputStream2);
            com.xiaomi.push.v.a(fileOutputStream);
            throw th;
        }
        com.xiaomi.push.v.a(fileOutputStream);
    }

    public static b a(Context context, String str, boolean z) {
        Bitmap bitmapB;
        ByteArrayInputStream byteArrayInputStream = null;
        b bVar = new b(null, 0L);
        try {
            try {
                bitmapB = b(context, str);
            } catch (Exception e) {
                e = e;
            }
            if (bitmapB != null) {
                bVar.f1013a = bitmapB;
                com.xiaomi.push.v.a((Closeable) null);
                return bVar;
            }
            a aVarA = a(str, z);
            if (aVarA == null) {
                com.xiaomi.push.v.a((Closeable) null);
                return bVar;
            }
            bVar.a = aVarA.a;
            byte[] bArr = aVarA.f1012a;
            if (bArr != null) {
                if (z) {
                    ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
                    try {
                        int iA = a(context, byteArrayInputStream2);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inSampleSize = iA;
                        bVar.f1013a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, bArr.length, options);
                        byteArrayInputStream = byteArrayInputStream2;
                    } catch (Exception e2) {
                        e = e2;
                        byteArrayInputStream = byteArrayInputStream2;
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                        com.xiaomi.push.v.a((Closeable) byteArrayInputStream);
                        return bVar;
                    } catch (Throwable th) {
                        th = th;
                        byteArrayInputStream = byteArrayInputStream2;
                        com.xiaomi.push.v.a((Closeable) byteArrayInputStream);
                        throw th;
                    }
                } else {
                    bVar.f1013a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, bArr.length);
                }
            }
            a(context, aVarA.f1012a, str);
            com.xiaomi.push.v.a((Closeable) byteArrayInputStream);
            return bVar;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
