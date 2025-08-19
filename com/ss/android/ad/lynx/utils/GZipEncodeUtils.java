package com.ss.android.ad.lynx.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes3.dex */
public class GZipEncodeUtils {
    public static byte[] compress(byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ad.ly.ut.GZipEncodeUtils", "com3", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream2 = gZIPOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.ad.ly.ut.GZipEncodeUtils", "com3", "java/lang/Exception", ProfileManager.VERSION);
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                    throw th;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.ad.ly.ut.GZipEncodeUtils", "com3", "java/lang/Exception", ProfileManager.VERSION);
                    throw th;
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055 A[Catch: IOException -> 0x0059, TRY_LEAVE, TryCatch #0 {IOException -> 0x0059, blocks: (B:24:0x0050, B:26:0x0055), top: B:31:0x0050 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] decompress(byte[] r10) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r6 = "1"
            java.lang.String r5 = "dec3"
            java.lang.String r4 = "c.s.a.ad.ly.ut.GZipEncodeUtils"
            java.io.ByteArrayOutputStream r9 = new java.io.ByteArrayOutputStream
            r9.<init>()
            java.io.ByteArrayInputStream r8 = new java.io.ByteArrayInputStream
            r8.<init>(r10)
            r0 = 0
            java.util.zip.GZIPInputStream r3 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            r3.<init>(r8)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            r0 = 2048(0x800, float:2.87E-42)
            byte[] r2 = new byte[r0]     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L4f
        L1c:
            int r1 = r3.read(r2)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L4f
            if (r1 < 0) goto L27
            r0 = 0
            r9.write(r2, r0, r1)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L4f
            goto L1c
        L27:
            r8.close()     // Catch: java.io.IOException -> L43
            r3.close()     // Catch: java.io.IOException -> L43
            goto L4a
        L2e:
            r1 = move-exception
            goto L35
        L30:
            r1 = move-exception
            r3 = r0
            goto L50
        L33:
            r1 = move-exception
            r3 = r0
        L35:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Throwable -> L4f
            r8.close()     // Catch: java.io.IOException -> L43
            if (r3 == 0) goto L4a
            r3.close()     // Catch: java.io.IOException -> L43
            goto L4a
        L43:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L4a:
            byte[] r0 = r9.toByteArray()
            return r0
        L4f:
            r1 = move-exception
        L50:
            r8.close()     // Catch: java.io.IOException -> L59
            if (r3 == 0) goto L60
            r3.close()     // Catch: java.io.IOException -> L59
            throw r1
        L59:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L60:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ad.lynx.utils.GZipEncodeUtils.decompress(byte[]):byte[]");
    }
}
