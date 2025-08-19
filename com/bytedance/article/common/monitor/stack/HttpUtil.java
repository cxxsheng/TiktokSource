package com.bytedance.article.common.monitor.stack;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.zip.Deflater;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes3.dex */
public final class HttpUtil {
    public static byte[] LIZJ(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 != i) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public enum CompressType {
        NONE(0),
        GZIP(1),
        DEFLATER(2);

        public final int nativeInt;

        CompressType(int i) {
            this.nativeInt = i;
        }
    }

    public static void LIZ(String str, byte[] bArr, CompressType compressType) throws IOException {
        String str2;
        String str3;
        if (str == null) {
            return;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        int length = bArr.length;
        if (CompressType.GZIP == compressType && length > 128) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.close();
                bArr = byteArrayOutputStream.toByteArray();
                str2 = "gzip";
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.art1.com.mon.stack.HttpUtil", "excutePost", "java/lang/Throwable", ProfileManager.VERSION);
                    return;
                } finally {
                    gZIPOutputStream.close();
                }
            }
        } else if (CompressType.DEFLATER == compressType && length > 128) {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(8192);
            Deflater deflater = new Deflater();
            deflater.setInput(bArr);
            deflater.finish();
            byte[] bArr2 = new byte[8192];
            while (!deflater.finished()) {
                byteArrayOutputStream2.write(bArr2, 0, deflater.deflate(bArr2));
            }
            deflater.end();
            bArr = byteArrayOutputStream2.toByteArray();
            str2 = "deflate";
        } else {
            str2 = null;
        }
        byte[] bArrEncrypt = TTEncryptUtils.encrypt(bArr, bArr.length);
        if (bArrEncrypt != null) {
            if (TextUtils.isEmpty(new URL(str).getQuery())) {
                if (!str.endsWith("?")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("?");
                    str = StringBuilderCache.release(sb);
                }
            } else if (!str.endsWith("&")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("&");
                str = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("tt_data=a");
            str = StringBuilderCache.release(sb3);
            str3 = "application/octet-stream;tt-data=a";
        } else {
            str3 = "application/json; charset=utf-8";
            bArrEncrypt = bArr;
        }
        LIZIZ(str, bArrEncrypt, str3, str2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055 A[Catch: all -> 0x00d2, TryCatch #1 {all -> 0x00d2, blocks: (B:9:0x002b, B:11:0x0031, B:12:0x0035, B:14:0x003b, B:16:0x0043, B:17:0x004f, B:19:0x0055, B:21:0x005c, B:22:0x0061, B:24:0x0070, B:26:0x0073, B:27:0x0085, B:29:0x008d, B:47:0x00c8, B:48:0x00d1), top: B:68:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[Catch: all -> 0x00d2, TryCatch #1 {all -> 0x00d2, blocks: (B:9:0x002b, B:11:0x0031, B:12:0x0035, B:14:0x003b, B:16:0x0043, B:17:0x004f, B:19:0x0055, B:21:0x005c, B:22:0x0061, B:24:0x0070, B:26:0x0073, B:27:0x0085, B:29:0x008d, B:47:0x00c8, B:48:0x00d1), top: B:68:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d A[Catch: all -> 0x00d2, TRY_LEAVE, TryCatch #1 {all -> 0x00d2, blocks: (B:9:0x002b, B:11:0x0031, B:12:0x0035, B:14:0x003b, B:16:0x0043, B:17:0x004f, B:19:0x0055, B:21:0x005c, B:22:0x0061, B:24:0x0070, B:26:0x0073, B:27:0x0085, B:29:0x008d, B:47:0x00c8, B:48:0x00d1), top: B:68:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c8 A[Catch: all -> 0x00d2, TRY_ENTER, TryCatch #1 {all -> 0x00d2, blocks: (B:9:0x002b, B:11:0x0031, B:12:0x0035, B:14:0x003b, B:16:0x0043, B:17:0x004f, B:19:0x0055, B:21:0x005c, B:22:0x0061, B:24:0x0070, B:26:0x0073, B:27:0x0085, B:29:0x008d, B:47:0x00c8, B:48:0x00d1), top: B:68:0x002b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] LIZIZ(java.lang.String r10, byte[] r11, java.lang.String r12, java.lang.String r13, boolean r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.article.common.monitor.stack.HttpUtil.LIZIZ(java.lang.String, byte[], java.lang.String, java.lang.String, boolean):byte[]");
    }
}
