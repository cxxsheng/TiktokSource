package com.ss.android.ugc.aweme.ml.video.channel.middleware;

import X.C0M4N;
import com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$doLoadMore$2", f = "LoadDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class LoadDataMiddlewareKt$LoadDataMiddleware$1$doLoadMore$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0M4N $dispatcher;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LoadDataMiddlewareKt$LoadDataMiddleware$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadDataMiddlewareKt$LoadDataMiddleware$1$doLoadMore$2(LoadDataMiddlewareKt$LoadDataMiddleware$1 loadDataMiddlewareKt$LoadDataMiddleware$1, C0M4N c0m4n, Continuation<? super LoadDataMiddlewareKt$LoadDataMiddleware$1$doLoadMore$2> continuation) {
        super(2, continuation);
        this.this$0 = loadDataMiddlewareKt$LoadDataMiddleware$1;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoadDataMiddlewareKt$LoadDataMiddleware$1$doLoadMore$2 loadDataMiddlewareKt$LoadDataMiddleware$1$doLoadMore$2 = new LoadDataMiddlewareKt$LoadDataMiddleware$1$doLoadMore$2(this.this$0, this.$dispatcher, continuation);
        loadDataMiddlewareKt$LoadDataMiddleware$1$doLoadMore$2.L$0 = obj;
        return loadDataMiddlewareKt$LoadDataMiddleware$1$doLoadMore$2;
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
            LoadDataMiddlewareKt$LoadDataMiddleware$1 loadDataMiddlewareKt$LoadDataMiddleware$1 = this.this$0;
            MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository = loadDataMiddlewareKt$LoadDataMiddleware$1.LIZ;
            mLVideoChannelOutFlowRepository.getClass();
            loadDataMiddlewareKt$LoadDataMiddleware$1.LIZJ = FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(mLVideoChannelOutFlowRepository.LJIIJJI(PullType.LOAD_MORE_OUTER), new ALambdaS930S0100000_46(this.$dispatcher, 614)), new ALambdaS930S0100000_46(this.$dispatcher, 615)), coroutineScope);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
