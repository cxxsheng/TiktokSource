package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware;

import X.C09FF;
import X.C0M4N;
import X.C2202131B0m;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$3", f = "PadRefreshHistoryDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0M4N $dispatcher;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C2202131B0m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$3(C2202131B0m c2202131B0m, C0M4N c0m4n, Continuation<? super PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$3> continuation) {
        super(2, continuation);
        this.this$0 = c2202131B0m;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$3 padRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$3 = new PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$3(this.this$0, this.$dispatcher, continuation);
        padRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$3.L$0 = obj;
        return padRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Job jobLaunchIn = FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(FlowKt.flowOn(FlowKt.flow(new PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1(this.this$0.LIZ.LJIILJJIL.LIZIZ(new C09FF(0L, 5)), null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), new ALambdaS888S0100000_4(this.$dispatcher, 590)), new ALambdaS888S0100000_4(this.$dispatcher, 591)), (CoroutineScope) this.L$0);
            Job job = this.this$0.LIZIZ;
            if (job == null || !job.isActive()) {
                this.this$0.LIZIZ = jobLaunchIn;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
