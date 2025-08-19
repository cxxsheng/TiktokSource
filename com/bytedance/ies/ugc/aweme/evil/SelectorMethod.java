package com.bytedance.ies.ugc.aweme.evil;

import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.script.core.method.IMethod;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SelectorMethod implements IMethod {
    public final Method method;
    public final NodeHolder obj;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025 A[Catch: all -> 0x0041, TRY_ENTER, TryCatch #0 {all -> 0x0041, blocks: (B:11:0x0025, B:15:0x003d, B:12:0x002c, B:14:0x0035), top: B:22:0x002c }] */
    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof java.util.List
            r5 = 0
            if (r0 == 0) goto L17
            java.util.List r7 = (java.util.List) r7
        L7:
            com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder r4 = r6.obj
            java.lang.reflect.Method r3 = r6.method
            r4.getClass()
            java.lang.String r0 = "method"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r2 = 0
            if (r7 == 0) goto L25
            goto L2c
        L17:
            if (r7 == 0) goto L23
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r7)
            r7 = r0
            goto L7
        L23:
            r7 = r5
            goto L7
        L25:
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L41
            java.lang.Object r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r3, r4, r0)     // Catch: java.lang.Throwable -> L41
            goto L3d
        L2c:
            boolean r0 = r7.isEmpty()     // Catch: java.lang.Throwable -> L41
            r1 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L25
            java.lang.Object[] r0 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L41
            r0[r2] = r7     // Catch: java.lang.Throwable -> L41
            java.lang.Object r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r3, r4, r0)     // Catch: java.lang.Throwable -> L41
        L3d:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L41
            goto L54
        L41:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.evi.ut.MethodUtils"
            java.lang.String r0 = "inv1met"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L54:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L5b
            return r1
        L5b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.SelectorMethod.invoke(java.lang.Object):java.lang.Object");
    }

    public SelectorMethod(NodeHolder obj, Method method) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(method, "method");
        this.obj = obj;
        this.method = method;
    }
}
