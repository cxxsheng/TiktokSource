package com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload;

import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingPreloadResourceModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload.ECMallColdStartResourcePreloadHelper$preload$1", f = "ECMallColdStartResourcePreloadHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes48.dex */
public final class ECMallColdStartResourcePreloadHelper$preload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ECMarketingPreloadResourceModel $preloadResource;
    public int label;
    public final /* synthetic */ ECMallColdStartResourcePreloadHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallColdStartResourcePreloadHelper$preload$1(ECMallColdStartResourcePreloadHelper eCMallColdStartResourcePreloadHelper, ECMarketingPreloadResourceModel eCMarketingPreloadResourceModel, Continuation<? super ECMallColdStartResourcePreloadHelper$preload$1> continuation) {
        super(2, continuation);
        this.this$0 = eCMallColdStartResourcePreloadHelper;
        this.$preloadResource = eCMarketingPreloadResourceModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECMallColdStartResourcePreloadHelper$preload$1(this.this$0, this.$preloadResource, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016 A[PHI: r1
      0x0016: PHI (r1v8 java.util.List<com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingImageModel>) = 
      (r1v2 java.util.List<com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingImageModel>)
      (r1v9 java.util.List<com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingImageModel>)
     binds: [B:15:0x0026, B:8:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e A[Catch: all -> 0x00c5, TryCatch #0 {all -> 0x00c5, blocks: (B:17:0x002c, B:24:0x003e, B:26:0x0044, B:27:0x0048, B:30:0x0052, B:32:0x005e, B:34:0x0064, B:42:0x007b, B:44:0x0081, B:45:0x0085, B:48:0x008f, B:54:0x00a1, B:56:0x00a7, B:57:0x00ab, B:59:0x00b1, B:60:0x00b5, B:47:0x008b, B:35:0x006f, B:29:0x004e, B:14:0x0022, B:16:0x0028, B:11:0x0018, B:13:0x001e), top: B:67:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006f A[Catch: all -> 0x00c5, TryCatch #0 {all -> 0x00c5, blocks: (B:17:0x002c, B:24:0x003e, B:26:0x0044, B:27:0x0048, B:30:0x0052, B:32:0x005e, B:34:0x0064, B:42:0x007b, B:44:0x0081, B:45:0x0085, B:48:0x008f, B:54:0x00a1, B:56:0x00a7, B:57:0x00ab, B:59:0x00b1, B:60:0x00b5, B:47:0x008b, B:35:0x006f, B:29:0x004e, B:14:0x0022, B:16:0x0028, B:11:0x0018, B:13:0x001e), top: B:67:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            if (r0 != 0) goto Ldb
            kotlin.ResultKt.throwOnFailure(r9)
            com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload.ECMallColdStartResourcePreloadHelper r6 = r8.this$0
            com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingPreloadResourceModel r7 = r8.$preloadResource
            r5 = 0
            if (r7 == 0) goto L12
            goto L18
        L12:
            r1 = r5
            if (r7 == 0) goto L16
            goto L22
        L16:
            r0 = r5
            goto L2c
        L18:
            com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingResourceGroup r0 = r7.getPriorityHighResourceGroup()     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto L12
            java.util.List r1 = r0.getImageList()     // Catch: java.lang.Throwable -> Lc5
        L22:
            com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingResourceGroup r0 = r7.getPriorityMediumResourceGroup()     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto L16
            java.util.List r0 = r0.getImageList()     // Catch: java.lang.Throwable -> Lc5
        L2c:
            r6.getClass()     // Catch: java.lang.Throwable -> Lc5
            com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload.ECMallColdStartResourcePreloadHelper.LIZ(r1, r0)     // Catch: java.lang.Throwable -> Lc5
            r6.LIZLLL(r7)     // Catch: java.lang.Throwable -> Lc5
            if (r7 == 0) goto L38
            goto L3e
        L38:
            r3 = r5
            if (r7 == 0) goto L3c
            goto L48
        L3c:
            r2 = r5
            goto L52
        L3e:
            com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingResourceGroup r0 = r7.getPriorityHighResourceGroup()     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto L38
            java.util.List r3 = r0.getImageList()     // Catch: java.lang.Throwable -> Lc5
        L48:
            com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingResourceGroup r0 = r7.getPriorityMediumResourceGroup()     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto L3c
            java.util.List r2 = r0.getImageList()     // Catch: java.lang.Throwable -> Lc5
        L52:
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r6.LJIJ     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "total"
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Lc5
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto L6f
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto L6f
            com.facebook.imagepipeline.common.Priority r0 = com.facebook.imagepipeline.common.Priority.HIGH     // Catch: java.lang.Throwable -> Lc5
            r6.LJIIIIZZ(r3, r0)     // Catch: java.lang.Throwable -> Lc5
            com.facebook.imagepipeline.common.Priority r0 = com.facebook.imagepipeline.common.Priority.MEDIUM     // Catch: java.lang.Throwable -> Lc5
            r6.LJIIIIZZ(r2, r0)     // Catch: java.lang.Throwable -> Lc5
            goto L72
        L6f:
            r6.LIZIZ()     // Catch: java.lang.Throwable -> Lc5
        L72:
            if (r7 == 0) goto L75
            goto L7b
        L75:
            r4 = r5
            if (r7 == 0) goto L79
            goto L85
        L79:
            r2 = r5
            goto L8f
        L7b:
            com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingResourceGroup r0 = r7.getPriorityHighResourceGroup()     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto L75
            java.util.List r4 = r0.getAnimationList()     // Catch: java.lang.Throwable -> Lc5
        L85:
            com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingResourceGroup r0 = r7.getPriorityMediumResourceGroup()     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto L79
            java.util.List r2 = r0.getAnimationList()     // Catch: java.lang.Throwable -> Lc5
        L8f:
            kotlin.jvm.internal.ALambdaS523S0200000_51 r1 = new kotlin.jvm.internal.ALambdaS523S0200000_51     // Catch: java.lang.Throwable -> Lc5
            r0 = 21
            r1.<init>(r6, r2, r0)     // Catch: java.lang.Throwable -> Lc5
            r3 = 1
            r6.LJII(r4, r1, r3)     // Catch: java.lang.Throwable -> Lc5
            if (r7 == 0) goto L9d
            goto La1
        L9d:
            r2 = r5
            if (r7 == 0) goto Lb5
            goto Lab
        La1:
            com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingResourceGroup r0 = r7.getPriorityHighResourceGroup()     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto L9d
            java.util.List r2 = r0.getTemplateList()     // Catch: java.lang.Throwable -> Lc5
        Lab:
            com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingResourceGroup r0 = r7.getPriorityMediumResourceGroup()     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto Lb5
            java.util.List r5 = r0.getTemplateList()     // Catch: java.lang.Throwable -> Lc5
        Lb5:
            kotlin.jvm.internal.ALambdaS523S0200000_51 r1 = new kotlin.jvm.internal.ALambdaS523S0200000_51     // Catch: java.lang.Throwable -> Lc5
            r0 = 22
            r1.<init>(r6, r5, r0)     // Catch: java.lang.Throwable -> Lc5
            r6.LJIIIZ(r2, r1, r3)     // Catch: java.lang.Throwable -> Lc5
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lc5
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lc5
            goto Ld8
        Lc5:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com2.sd.ma.col6.pre1.ECMallColdStartResourcePreloadHelper$preload$1"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Ld8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ldb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload.ECMallColdStartResourcePreloadHelper$preload$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
