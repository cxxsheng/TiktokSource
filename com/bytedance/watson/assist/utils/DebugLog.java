package com.bytedance.watson.assist.utils;

/* loaded from: classes21.dex */
public class DebugLog {
    public static final boolean LIZ;
    public static boolean LIZIZ;

    public static void d(String str) {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    static {
        /*
            java.lang.String r8 = "debug.watson.log"
            java.lang.String r6 = "1"
            java.lang.String r5 = "gint3"
            java.lang.String r4 = "c.b.watson.ass36.ut.sys5"
            java.lang.reflect.Method r7 = com.bytedance.watson.assist.utils.SystemProperties.LIZIZ
            r3 = 0
            r2 = 1
            if (r7 == 0) goto L44
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]     // Catch: java.lang.IllegalAccessException -> L27 java.lang.IllegalArgumentException -> L31 java.lang.reflect.InvocationTargetException -> L3b
            r1[r3] = r8     // Catch: java.lang.IllegalAccessException -> L27 java.lang.IllegalArgumentException -> L31 java.lang.reflect.InvocationTargetException -> L3b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.IllegalAccessException -> L27 java.lang.IllegalArgumentException -> L31 java.lang.reflect.InvocationTargetException -> L3b
            r1[r2] = r0     // Catch: java.lang.IllegalAccessException -> L27 java.lang.IllegalArgumentException -> L31 java.lang.reflect.InvocationTargetException -> L3b
            r0 = 0
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r7, r0, r1)     // Catch: java.lang.IllegalAccessException -> L27 java.lang.IllegalArgumentException -> L31 java.lang.reflect.InvocationTargetException -> L3b
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.IllegalAccessException -> L27 java.lang.IllegalArgumentException -> L31 java.lang.reflect.InvocationTargetException -> L3b
            int r0 = r0.intValue()     // Catch: java.lang.IllegalAccessException -> L27 java.lang.IllegalArgumentException -> L31 java.lang.reflect.InvocationTargetException -> L3b
            if (r0 != r2) goto L44
            goto L45
        L27:
            r1 = move-exception
            java.lang.String r0 = "java/lang/IllegalAccessException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            goto L44
        L31:
            r1 = move-exception
            java.lang.String r0 = "java/lang/IllegalArgumentException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            goto L44
        L3b:
            r1 = move-exception
            java.lang.String r0 = "java/lang/reflect/InvocationTargetException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L44:
            r2 = 0
        L45:
            com.bytedance.watson.assist.utils.DebugLog.LIZ = r2
            com.bytedance.watson.assist.utils.DebugLog.LIZIZ = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.watson.assist.utils.DebugLog.<clinit>():void");
    }

    public static void LIZ(String str) {
        LIZIZ("watson_assist", str);
    }

    public static void LIZJ(String str) {
        LIZLLL("watson_assist", str);
    }

    public static void LJ(String str) {
        if (LIZIZ) {
            FileUtils.alog(5, "watson_assist", str);
        }
    }

    public static void LIZIZ(String str, String str2) {
        if (LIZIZ) {
            FileUtils.alog(6, str, str2);
        }
    }

    public static void LIZLLL(String str, String str2) {
        if (LIZIZ) {
            FileUtils.alog(4, str, str2);
        }
    }
}
