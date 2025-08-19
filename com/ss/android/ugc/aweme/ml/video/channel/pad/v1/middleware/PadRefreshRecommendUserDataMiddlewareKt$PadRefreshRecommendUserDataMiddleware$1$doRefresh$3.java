package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware;

import X.C0M4N;
import X.C2202111B0k;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$3", f = "PadRefreshRecommendUserDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0M4N $dispatcher;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C2202111B0k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$3(C2202111B0k c2202111B0k, C0M4N c0m4n, Continuation<? super PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$3> continuation) {
        super(2, continuation);
        this.this$0 = c2202111B0k;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$3 padRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$3 = new PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$3(this.this$0, this.$dispatcher, continuation);
        padRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$3.L$0 = obj;
        return padRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1B0j, com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Job jobLaunchIn = FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(this.this$0.LIZ.LIZ(0L), new ALambdaS917S0100000_33(this.$dispatcher, 476)), new ALambdaS917S0100000_33(this.$dispatcher, 477)), (CoroutineScope) this.L$0);
            Job job = this.this$0.LIZIZ;
            if (job == null || !job.isActive()) {
                this.this$0.LIZIZ = jobLaunchIn;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
