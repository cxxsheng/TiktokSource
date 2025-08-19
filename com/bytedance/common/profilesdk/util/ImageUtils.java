package com.bytedance.common.profilesdk.util;

import java.util.List;

/* loaded from: classes.dex */
public class ImageUtils {
    public static int chechImage(List<String> list) {
        return chechImage(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0040 A[Catch: all -> 0x004e, TryCatch #5 {all -> 0x004e, blocks: (B:4:0x0020, B:6:0x0026, B:8:0x002c, B:12:0x0046, B:10:0x0040), top: B:41:0x0020, outer: #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<java.lang.String> checkMaps(java.lang.String r9) {
        /*
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r2 = "]"
            java.lang.String r6 = "1"
            java.lang.String r5 = "checkMaps"
            java.lang.String r4 = "c.b.com.pro41.uti.ima38"
            java.io.File r1 = new java.io.File
            java.lang.String r0 = "/proc/self/maps"
            r1.<init>(r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.io.BufferedReader r8 = new java.io.BufferedReader     // Catch: java.io.IOException -> L6a java.io.FileNotFoundException -> L74
            java.io.FileReader r0 = new java.io.FileReader     // Catch: java.io.IOException -> L6a java.io.FileNotFoundException -> L74
            r0.<init>(r1)     // Catch: java.io.IOException -> L6a java.io.FileNotFoundException -> L74
            r8.<init>(r0)     // Catch: java.io.IOException -> L6a java.io.FileNotFoundException -> L74
        L20:
            java.lang.String r1 = r8.readLine()     // Catch: java.lang.Throwable -> L4e
            if (r1 == 0) goto L4a
            boolean r0 = r1.endsWith(r2)     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L40
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L4e
            r0.append(r9)     // Catch: java.lang.Throwable -> L4e
            r0.append(r2)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)     // Catch: java.lang.Throwable -> L4e
            boolean r0 = r1.endsWith(r0)     // Catch: java.lang.Throwable -> L4e
            if (r0 != 0) goto L46
        L40:
            boolean r0 = r1.endsWith(r9)     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L20
        L46:
            r3.add(r1)     // Catch: java.lang.Throwable -> L4e
            goto L20
        L4a:
            r8.close()     // Catch: java.io.IOException -> L6a java.io.FileNotFoundException -> L74
            return r3
        L4e:
            r2 = move-exception
            r0 = 0
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r7, r6)     // Catch: java.lang.Throwable -> L56
            throw r2     // Catch: java.lang.Throwable -> L54
        L54:
            r1 = move-exception
            goto L58
        L56:
            r1 = move-exception
            r2 = r0
        L58:
            if (r2 == 0) goto L66
            r8.close()     // Catch: java.lang.Throwable -> L5e
            goto L69
        L5e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)     // Catch: java.io.IOException -> L6a java.io.FileNotFoundException -> L74
            r2.addSuppressed(r0)     // Catch: java.io.IOException -> L6a java.io.FileNotFoundException -> L74
            goto L69
        L66:
            r8.close()     // Catch: java.io.IOException -> L6a java.io.FileNotFoundException -> L74
        L69:
            throw r1     // Catch: java.io.IOException -> L6a java.io.FileNotFoundException -> L74
        L6a:
            r1 = move-exception
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            return r3
        L74:
            r1 = move-exception
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.profilesdk.util.ImageUtils.checkMaps(java.lang.String):java.util.List");
    }
}
