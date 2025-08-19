package com.bytedance.common.utility.device;

/* loaded from: classes.dex */
public final class CmdSystemProperties {
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getSystemProperty(java.lang.String r9) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "gsyspro1"
            java.lang.String r4 = "c.b.com.uti1.dev.CmdSystemProperties"
            r8 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            java.lang.String r0 = "getprop "
            r1.append(r0)     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            r1.append(r9)     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            java.lang.Process r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(r2, r0)     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            java.io.InputStream r1 = r0.getInputStream()     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            java.lang.String r0 = "UTF-8"
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            r0 = 1024(0x400, float:1.435E-42)
            r3.<init>(r2, r0)     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            java.lang.String r1 = r3.readLine()     // Catch: java.io.IOException -> L44 java.lang.Throwable -> L4e
            r3.close()     // Catch: java.io.IOException -> L44 java.lang.Throwable -> L4e
            r3.close()     // Catch: java.io.IOException -> L3e
            goto L43
        L3e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            return r1
        L43:
            return r1
        L44:
            r0 = move-exception
            goto L4a
        L46:
            r1 = move-exception
            goto L50
        L48:
            r0 = move-exception
            r3 = r8
        L4a:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L4e
            goto L5b
        L4e:
            r1 = move-exception
            r8 = r3
        L50:
            if (r8 == 0) goto L5a
            r8.close()     // Catch: java.io.IOException -> L56
            throw r1
        L56:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L5a:
            throw r1
        L5b:
            if (r3 == 0) goto L65
            r3.close()     // Catch: java.io.IOException -> L61
            return r8
        L61:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L65:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.utility.device.CmdSystemProperties.getSystemProperty(java.lang.String):java.lang.String");
    }
}
