package com.bytedance.pangle.b.b;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class a {
    public static Method a;
    public static Method b;
    public static Method c;
    public static Method d;

    static {
        try {
            a = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            b = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            c = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
            d = Class.class.getDeclaredMethod("forName", String.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.b.b.a", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/init_pangle", "DoubleReflectorinit failed", th);
        }
    }

    public static Constructor a(Class<?> cls, Class<?>... clsArr) {
        Constructor constructor;
        Method method = c;
        if (method != null) {
            try {
                constructor = (Constructor) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[]{clsArr});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.b.b.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.w("Zeus_pangle", O.C("DoubleReflector", String.format("getConstructor %s<init>%s failed !!!", cls.getName(), 1)), th);
            }
        } else {
            constructor = null;
        }
        if (constructor != null) {
            return constructor;
        }
        return com.bytedance.pangle.b.a.a.a(cls, clsArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Field a(java.lang.Class<?> r8, java.lang.String r9) {
        /*
            java.lang.reflect.Method r2 = com.bytedance.pangle.b.b.a.a
            r1 = 0
            if (r2 == 0) goto L43
            r7 = 0
            r6 = 1
            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L17
            r0[r7] = r9     // Catch: java.lang.Throwable -> L17
            java.lang.Object r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r8, r0)     // Catch: java.lang.Throwable -> L17
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5     // Catch: java.lang.Throwable -> L17
            if (r5 == 0) goto L42
            r5.setAccessible(r6)     // Catch: java.lang.Throwable -> L1a
            goto L42
        L17:
            r4 = move-exception
            r5 = r1
            goto L1b
        L1a:
            r4 = move-exception
        L1b:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.pan24.b.b.a"
            java.lang.String r0 = "a"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r2 = "DoubleReflector"
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = r8.getName()
            r1[r7] = r0
            r1[r6] = r9
            java.lang.String r0 = "getField %s#%s failed !!!"
            java.lang.String r0 = java.lang.String.format(r0, r1)
            java.lang.String r1 = O.O.C(r2, r0)
            java.lang.String r0 = "Zeus_pangle"
            com.bytedance.pangle.log.ZeusLogger.w(r0, r1, r4)
        L42:
            r1 = r5
        L43:
            if (r1 == 0) goto L46
            return r1
        L46:
            java.lang.reflect.Field r0 = com.bytedance.pangle.b.a.a.a(r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.b.b.a.a(java.lang.Class, java.lang.String):java.lang.reflect.Field");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Method a(java.lang.Class<?> r9, java.lang.String r10, java.lang.Class<?>... r11) {
        /*
            java.lang.reflect.Method r2 = com.bytedance.pangle.b.b.a.b
            r1 = 0
            if (r2 == 0) goto L45
            r8 = 0
            r7 = 2
            r6 = 1
            java.lang.Object[] r0 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L1a
            r0[r8] = r10     // Catch: java.lang.Throwable -> L1a
            r0[r6] = r11     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r9, r0)     // Catch: java.lang.Throwable -> L1a
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch: java.lang.Throwable -> L1a
            if (r5 == 0) goto L44
            r5.setAccessible(r6)     // Catch: java.lang.Throwable -> L1d
            goto L44
        L1a:
            r4 = move-exception
            r5 = r1
            goto L1e
        L1d:
            r4 = move-exception
        L1e:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.pan24.b.b.a"
            java.lang.String r0 = "a"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r2 = "DoubleReflector"
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.String r0 = r9.getName()
            r1[r8] = r0
            r1[r6] = r10
            java.lang.String r0 = "getMethod %s#%s failed !!!"
            java.lang.String r0 = java.lang.String.format(r0, r1)
            java.lang.String r1 = O.O.C(r2, r0)
            java.lang.String r0 = "Zeus_pangle"
            com.bytedance.pangle.log.ZeusLogger.w(r0, r1, r4)
        L44:
            r1 = r5
        L45:
            if (r1 == 0) goto L48
            return r1
        L48:
            java.lang.reflect.Method r0 = com.bytedance.pangle.b.a.a.a(r9, r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.b.b.a.a(java.lang.Class, java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
    }
}
