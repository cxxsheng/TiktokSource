package com.bytedance.android.shopping.abscontainer.commonbiz.data.remote;

/* loaded from: classes53.dex */
public final class CheckOrderRepository {
    public static final CheckOrderRepository LIZ = new CheckOrderRepository();

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r8, java.util.Map<java.lang.String, java.lang.String> r9, java.util.Map<java.lang.String, ? extends java.lang.Object> r10, kotlin.coroutines.Continuation<? super X.C355750DqM> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.bytedance.android.shopping.abscontainer.commonbiz.data.remote.CheckOrderRepository$checkPayStatus$1
            if (r0 == 0) goto L20
            r4 = r11
            com.bytedance.android.shopping.abscontainer.commonbiz.data.remote.CheckOrderRepository$checkPayStatus$1 r4 = (com.bytedance.android.shopping.abscontainer.commonbiz.data.remote.CheckOrderRepository$checkPayStatus$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 != r1) goto L26
            goto L41
        L20:
            com.bytedance.android.shopping.abscontainer.commonbiz.data.remote.CheckOrderRepository$checkPayStatus$1 r4 = new com.bytedance.android.shopping.abscontainer.commonbiz.data.remote.CheckOrderRepository$checkPayStatus$1
            r4.<init>(r7, r11)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r3)
            X.0Dqo r0 = com.bytedance.android.shopping.abscontainer.commonbiz.platform.net.PlatformCheckOrderAPI.LIZ     // Catch: java.lang.Exception -> L52
            r0.getClass()     // Catch: java.lang.Exception -> L52
            com.bytedance.android.shopping.abscontainer.commonbiz.platform.net.PlatformCheckOrderAPI r0 = X.C356030Dqo.LIZIZ     // Catch: java.lang.Exception -> L52
            r4.label = r1     // Catch: java.lang.Exception -> L52
            java.lang.Object r3 = r0.checkPayStatus(r8, r9, r10, r4)     // Catch: java.lang.Exception -> L52
            if (r3 != r2) goto L44
            return r2
        L41:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L52
        L44:
            com.bytedance.retrofit2.SsResponse r3 = (com.bytedance.retrofit2.SsResponse) r3     // Catch: java.lang.Exception -> L52
            java.lang.Object r1 = r3.body()     // Catch: java.lang.Exception -> L52
            java.lang.String r0 = "body(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L52
            X.0DqM r1 = (X.C355750DqM) r1     // Catch: java.lang.Exception -> L52
            return r1
        L52:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.abscontainer.commonbiz.dat.rem.CheckOrderRepository"
            java.lang.String r0 = "checkPayStatus"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            X.0DqM r1 = new X.0DqM
            r2 = 0
            r3 = r2
            r4 = r2
            r5 = r2
            r6 = r2
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.abscontainer.commonbiz.data.remote.CheckOrderRepository.LIZ(java.lang.String, java.util.Map, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
