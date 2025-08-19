package com.bytedance.android.shopping.skubuy.platform.data.api;

import X.C350720DiF;
import X.InterfaceC355690DqG;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.buynow.ultimate.data.remote.UltimateBuyNowApi;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes53.dex */
public final class PlatformSkuBuyRepository implements InterfaceC355690DqG {
    public static final PlatformSkuBuyRepository LIZ = new PlatformSkuBuyRepository();
    public static final SkuBuyApi LIZIZ;

    @DebugMetadata(c = "com.bytedance.android.shopping.skubuy.platform.data.api.PlatformSkuBuyRepository", f = "PlatformSkuBuyRepository.kt", i = {}, l = {21}, m = "createOrder", n = {}, s = {})
    /* renamed from: com.bytedance.android.shopping.skubuy.platform.data.api.PlatformSkuBuyRepository$createOrder$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlatformSkuBuyRepository.this.createOrder(null, null, this);
        }
    }

    @Override // X.InterfaceC355690DqG
    public final void LIZ() {
    }

    static {
        ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
        UltimateBuyNowApi.LIZ.getClass();
        LIZIZ = (SkuBuyApi) eCNetworkService.create(C350720DiF.LIZIZ, SkuBuyApi.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    @Override // X.InterfaceC355690DqG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createOrder(X.C356130Dqy r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super X.C355860DqX> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.bytedance.android.shopping.skubuy.platform.data.api.PlatformSkuBuyRepository.AnonymousClass1
            if (r0 == 0) goto L20
            r4 = r8
            com.bytedance.android.shopping.skubuy.platform.data.api.PlatformSkuBuyRepository$createOrder$1 r4 = (com.bytedance.android.shopping.skubuy.platform.data.api.PlatformSkuBuyRepository.AnonymousClass1) r4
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
            goto L3c
        L20:
            com.bytedance.android.shopping.skubuy.platform.data.api.PlatformSkuBuyRepository$createOrder$1 r4 = new com.bytedance.android.shopping.skubuy.platform.data.api.PlatformSkuBuyRepository$createOrder$1
            r4.<init>(r8)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r3)
            com.bytedance.android.shopping.skubuy.platform.data.api.SkuBuyApi r0 = com.bytedance.android.shopping.skubuy.platform.data.api.PlatformSkuBuyRepository.LIZIZ     // Catch: java.lang.Exception -> L4d
            r4.label = r1     // Catch: java.lang.Exception -> L4d
            java.lang.Object r3 = r0.createOrder(r6, r7, r4)     // Catch: java.lang.Exception -> L4d
            if (r3 != r2) goto L3f
            return r2
        L3c:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L4d
        L3f:
            com.bytedance.retrofit2.SsResponse r3 = (com.bytedance.retrofit2.SsResponse) r3     // Catch: java.lang.Exception -> L4d
            java.lang.Object r1 = r3.body()     // Catch: java.lang.Exception -> L4d
            java.lang.String r0 = "body(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L4d
            X.0DqX r1 = (X.C355860DqX) r1     // Catch: java.lang.Exception -> L4d
            return r1
        L4d:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.skubuy.pla.dat.api.PlatformSkuBuyRepository"
            java.lang.String r2 = "createOrder"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0DqX r1 = new X.0DqX
            r0 = 0
            r1.<init>(r0, r0)
            X.C0HNX.LIZ(r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.skubuy.platform.data.api.PlatformSkuBuyRepository.createOrder(X.0Dqy, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
