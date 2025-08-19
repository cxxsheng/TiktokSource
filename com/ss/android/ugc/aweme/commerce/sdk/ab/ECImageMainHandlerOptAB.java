package com.ss.android.ugc.aweme.commerce.sdk.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("ec_image_main_handler_opt_enable")
/* loaded from: classes32.dex */
public final class ECImageMainHandlerOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS335S0000000_37.get$arr$(439));

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.Object r5, boolean r6, boolean r7) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.commerce.sdk.ab.ECImageMainHandlerOptAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 0
            if (r0 != 0) goto L10
            return r3
        L10:
            if (r6 != 0) goto L87
            if (r7 != 0) goto L87
            java.lang.Thread r2 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r0)
            java.lang.String r0 = "ECImageMainHandlerOptAB_isMainThread"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            android.os.Looper r0 = r1.getLooper()
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.getLooperThread(r0)
            if (r2 != r0) goto L31
            return r3
        L31:
            boolean r0 = r5 instanceof X.InterfaceC1884090z1I
            r4 = 0
            if (r0 == 0) goto L55
            X.0z1I r5 = (X.InterfaceC1884090z1I) r5
            com.facebook.imagepipeline.request.ImageRequest r0 = r5.getImageRequest()
            if (r0 == 0) goto L87
            android.net.Uri r0 = r0.getSourceUri()
            if (r0 == 0) goto L87
            java.lang.String r2 = r0.toString()
        L48:
            if (r2 == 0) goto L87
            java.lang.String r1 = "from_ec_image_loaded=1"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r2, r1, r3, r0, r4)
            if (r0 == 0) goto L87
            r3 = 1
            return r3
        L55:
            boolean r0 = r5 instanceof X.C1885020z2n
            if (r0 == 0) goto L87
            X.0z2n r5 = (X.C1885020z2n) r5
            com.facebook.common.internal.Supplier r1 = r5.LJFF()
            boolean r0 = r1 instanceof com.facebook.drawee.controller.AbstractDraweeControllerBuilder.c
            if (r0 == 0) goto L7c
            com.facebook.drawee.controller.AbstractDraweeControllerBuilder$c r1 = (com.facebook.drawee.controller.AbstractDraweeControllerBuilder.c) r1
            java.lang.Object r1 = r1.LIZ()
            boolean r0 = r1 instanceof com.facebook.imagepipeline.request.ImageRequest
            if (r0 == 0) goto L87
            com.facebook.imagepipeline.request.ImageRequest r1 = (com.facebook.imagepipeline.request.ImageRequest) r1
            if (r1 == 0) goto L87
            android.net.Uri r0 = r1.getSourceUri()
            if (r0 == 0) goto L87
            java.lang.String r2 = r0.toString()
            goto L48
        L7c:
            com.facebook.common.internal.Supplier r0 = r5.LJFF()
            if (r0 == 0) goto L87
            java.lang.String r2 = r0.toString()
            goto L48
        L87:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.ab.ECImageMainHandlerOptAB.LIZ(java.lang.Object, boolean, boolean):boolean");
    }
}
