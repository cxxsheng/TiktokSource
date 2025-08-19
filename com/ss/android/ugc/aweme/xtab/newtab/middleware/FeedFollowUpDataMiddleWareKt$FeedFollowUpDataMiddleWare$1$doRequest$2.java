package com.ss.android.ugc.aweme.xtab.newtab.middleware;

import X.C0M4N;
import X.C933490aI4;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.middleware.FeedFollowUpDataMiddleWareKt$FeedFollowUpDataMiddleWare$1$doRequest$2", f = "FeedFollowUpDataMiddleWare.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class FeedFollowUpDataMiddleWareKt$FeedFollowUpDataMiddleWare$1$doRequest$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0M4N $dispatcher;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C933490aI4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedFollowUpDataMiddleWareKt$FeedFollowUpDataMiddleWare$1$doRequest$2(C933490aI4 c933490aI4, C0M4N c0m4n, Continuation<? super FeedFollowUpDataMiddleWareKt$FeedFollowUpDataMiddleWare$1$doRequest$2> continuation) {
        super(2, continuation);
        this.this$0 = c933490aI4;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeedFollowUpDataMiddleWareKt$FeedFollowUpDataMiddleWare$1$doRequest$2 feedFollowUpDataMiddleWareKt$FeedFollowUpDataMiddleWare$1$doRequest$2 = new FeedFollowUpDataMiddleWareKt$FeedFollowUpDataMiddleWare$1$doRequest$2(this.this$0, this.$dispatcher, continuation);
        feedFollowUpDataMiddleWareKt$FeedFollowUpDataMiddleWare$1$doRequest$2.L$0 = obj;
        return feedFollowUpDataMiddleWareKt$FeedFollowUpDataMiddleWare$1$doRequest$2;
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
            C933490aI4 c933490aI4 = this.this$0;
            c933490aI4.LIZ = FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(c933490aI4.LIZIZ.LIZIZ(new Object() { // from class: X.0aIa
            }), new ALambdaS906S0100000_22(this.$dispatcher, 723)), new ALambdaS906S0100000_22(this.this$0, 724)), coroutineScope);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
