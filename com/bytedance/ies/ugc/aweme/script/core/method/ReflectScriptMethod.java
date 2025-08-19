package com.bytedance.ies.ugc.aweme.script.core.method;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class ReflectScriptMethod extends TargetMethod {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.reflect.Method] */
    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(java.lang.Object r12) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r11 = this;
            java.lang.Object r5 = r11.target
            boolean r0 = r5 instanceof java.lang.Class
            r9 = 1
            r8 = 0
            if (r0 == 0) goto L1c
            java.lang.Class r5 = (java.lang.Class) r5
            r10 = 1
        Lb:
            boolean r0 = r12 instanceof java.util.List
            r7 = 0
            if (r0 == 0) goto L3c
            r2 = r12
            java.util.List r2 = (java.util.List) r2
            int r0 = r2.size()
            if (r0 != 0) goto L22
            java.lang.Class[] r6 = new java.lang.Class[r8]
            goto L48
        L1c:
            java.lang.Class r5 = r5.getClass()
            r10 = 0
            goto Lb
        L22:
            int r0 = r2.size()
            java.lang.Class[] r6 = new java.lang.Class[r0]
            r1 = 0
        L29:
            int r0 = r2.size()
            if (r1 >= r0) goto L48
            java.lang.Object r0 = r2.get(r1)
            java.lang.Class r0 = r0.getClass()
            r6[r1] = r0
            int r1 = r1 + 1
            goto L29
        L3c:
            if (r12 == 0) goto L47
            java.lang.Class[] r6 = new java.lang.Class[r9]
            java.lang.Class r0 = r12.getClass()
            r6[r8] = r0
            goto L48
        L47:
            r6 = r7
        L48:
            java.lang.String r0 = r11.name     // Catch: java.lang.NoSuchMethodException -> L4f
            java.lang.reflect.Method r5 = r5.getMethod(r0, r6)     // Catch: java.lang.NoSuchMethodException -> L4f
            goto L72
        L4f:
            r0 = move-exception
            java.lang.String r4 = "c.b.ie.u.aw.scr8.co.met.ReflectScriptMethod"
            java.lang.String r3 = "inv1"
            java.lang.String r2 = "java/lang/NoSuchMethodException"
            java.lang.String r1 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            java.lang.String r0 = r11.name     // Catch: java.lang.NoSuchMethodException -> L6a
            java.lang.reflect.Method r5 = r5.getDeclaredMethod(r0, r6)     // Catch: java.lang.NoSuchMethodException -> L6a
            r5.setAccessible(r9)     // Catch: java.lang.NoSuchMethodException -> L68
            goto L72
        L68:
            r0 = move-exception
            goto L6c
        L6a:
            r0 = move-exception
            r5 = r7
        L6c:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L72:
            if (r5 == 0) goto L80
            if (r6 != 0) goto L81
            if (r10 != 0) goto L7a
            java.lang.Object r7 = r11.target
        L7a:
            java.lang.Object[] r0 = new java.lang.Object[r8]
            java.lang.Object r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r5, r7, r0)
        L80:
            return r7
        L81:
            if (r10 != 0) goto L85
            java.lang.Object r7 = r11.target
        L85:
            java.lang.Object[] r0 = new java.lang.Object[r9]
            r0[r8] = r12
            java.lang.Object r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r5, r7, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.script.core.method.ReflectScriptMethod.invoke(java.lang.Object):java.lang.Object");
    }

    public ReflectScriptMethod(String str, Object obj) {
        super(str, obj);
    }

    public static TargetMethod create(String str, Object obj) throws SecurityException {
        Class<?> cls = obj.getClass();
        Method[] methods = cls.getMethods();
        int length = methods.length;
        int i = 0;
        while (true) {
            if (i < length) {
                if (TextUtils.equals(methods[i].getName(), str)) {
                    break;
                }
                i++;
            } else {
                for (Method method : cls.getDeclaredMethods()) {
                    if (!TextUtils.equals(method.getName(), str)) {
                    }
                }
                return null;
            }
        }
        return new ReflectScriptMethod(str, obj);
    }
}
