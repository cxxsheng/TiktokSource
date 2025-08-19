package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware;

import X.C0M4N;
import X.C1701930uHU;
import X.C1B38;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$3", f = "PadHistoryPageLoadDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1B38 $action;
    public final /* synthetic */ C1701930uHU $data;
    public final /* synthetic */ C0M4N $dispatcher;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$3(PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1 padHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1, C1701930uHU c1701930uHU, C1B38 c1b38, C0M4N c0m4n, Continuation<? super PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$3> continuation) {
        super(2, continuation);
        this.this$0 = padHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1;
        this.$data = c1701930uHU;
        this.$action = c1b38;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$3 padHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$3 = new PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$3(this.this$0, this.$data, this.$action, this.$dispatcher, continuation);
        padHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$3.L$0 = obj;
        return padHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$3;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1 padHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1 = this.this$0;
            Job jobLaunchIn = FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(FlowKt.onStart(padHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1.LIZ.LIZLLL(this.$data.LIZJ, padHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1.LIZLLL(), this.$action), new PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$3$tempJob$1(this.$dispatcher, null)), new ALambdaS930S0100000_46(this.$dispatcher, 657)), new ALambdaS518S0200000_46(this.$data, this.$dispatcher, 145)), coroutineScope);
            if (!this.this$0.LIZLLL()) {
                this.this$0.LIZIZ = jobLaunchIn;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
