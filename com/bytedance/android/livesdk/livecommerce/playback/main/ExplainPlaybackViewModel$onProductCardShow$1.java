package com.bytedance.android.livesdk.livecommerce.playback.main;

import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$onProductCardShow$1", f = "ExplainPlaybackViewModel.kt", i = {}, l = {611}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ExplainPlaybackViewModel$onProductCardShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $position;
    public final /* synthetic */ ECUIPromotion $uiPromotion;
    public int label;
    public final /* synthetic */ ExplainPlaybackViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackViewModel$onProductCardShow$1(ExplainPlaybackViewModel explainPlaybackViewModel, int i, ECUIPromotion eCUIPromotion, Continuation<? super ExplainPlaybackViewModel$onProductCardShow$1> continuation) {
        super(2, continuation);
        this.this$0 = explainPlaybackViewModel;
        this.$position = i;
        this.$uiPromotion = eCUIPromotion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExplainPlaybackViewModel$onProductCardShow$1(this.this$0, this.$position, this.$uiPromotion, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:18:0x006d, B:19:0x0070, B:12:0x0043, B:14:0x004b, B:21:0x0074, B:23:0x0078, B:9:0x0017, B:11:0x002d, B:15:0x0056), top: B:29:0x0007 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 1
            if (r0 == 0) goto L14
            if (r0 != r5) goto Lc
            goto L6d
        Lc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L14:
            kotlin.ResultKt.throwOnFailure(r8)
            com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel r0 = r7.this$0     // Catch: java.lang.Exception -> L8d
            kotlin.Lazy r0 = r0.n     // Catch: java.lang.Exception -> L8d
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L8d
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> L8d
            int r0 = r7.$position     // Catch: java.lang.Exception -> L8d
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> L8d
            boolean r0 = r1.containsKey(r0)     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L56
            com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel r0 = r7.this$0     // Catch: java.lang.Exception -> L8d
            kotlin.Lazy r0 = r0.n     // Catch: java.lang.Exception -> L8d
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L8d
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> L8d
            int r0 = r7.$position     // Catch: java.lang.Exception -> L8d
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> L8d
            java.lang.Object r8 = r1.get(r0)     // Catch: java.lang.Exception -> L8d
            X.0zV1 r8 = (X.C1902520zV1) r8     // Catch: java.lang.Exception -> L8d
        L43:
            int r3 = r7.$position     // Catch: java.lang.Exception -> L8d
            com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel r2 = r7.this$0     // Catch: java.lang.Exception -> L8d
            int r0 = r2.o     // Catch: java.lang.Exception -> L8d
            if (r3 != r0) goto Lb5
            com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$onProductCardShow$1$1 r1 = new com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$onProductCardShow$1$1     // Catch: java.lang.Exception -> L8d
            com.bytedance.android.ec.model.promotion.ECUIPromotion r0 = r7.$uiPromotion     // Catch: java.lang.Exception -> L8d
            r1.<init>()     // Catch: java.lang.Exception -> L8d
            r2.setState(r1)     // Catch: java.lang.Exception -> L8d
            goto Lb5
        L56:
            kotlinx.coroutines.CoroutineDispatcher r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> L8d
            com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$onProductCardShow$1$response$response$1 r3 = new com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$onProductCardShow$1$response$response$1     // Catch: java.lang.Exception -> L8d
            com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel r2 = r7.this$0     // Catch: java.lang.Exception -> L8d
            com.bytedance.android.ec.model.promotion.ECUIPromotion r1 = r7.$uiPromotion     // Catch: java.lang.Exception -> L8d
            r0 = 0
            r3.<init>(r2, r1, r0)     // Catch: java.lang.Exception -> L8d
            r7.label = r5     // Catch: java.lang.Exception -> L8d
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r4, r3, r7)     // Catch: java.lang.Exception -> L8d
            if (r8 != r6) goto L70
            goto L8c
        L6d:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L8d
        L70:
            X.0zV1 r8 = (X.C1902520zV1) r8     // Catch: java.lang.Exception -> L8d
            if (r8 == 0) goto L43
            int r0 = r8.statusCode     // Catch: java.lang.Exception -> L8d
            if (r0 != 0) goto L43
            com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel r0 = r7.this$0     // Catch: java.lang.Exception -> L8d
            kotlin.Lazy r0 = r0.n     // Catch: java.lang.Exception -> L8d
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L8d
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> L8d
            int r0 = r7.$position     // Catch: java.lang.Exception -> L8d
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> L8d
            r1.put(r0, r8)     // Catch: java.lang.Exception -> L8d
            goto L43
        L8c:
            return r6
        L8d:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.liv.pla14.mai.ExplainPlaybackViewModel$onProductCardShow$1"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "interaction initNormalData fail error:"
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ExplainPlaybackViewModel"
            X.C620210OEe.LIZIZ(r0, r1)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r4)
        Lb5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$onProductCardShow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
