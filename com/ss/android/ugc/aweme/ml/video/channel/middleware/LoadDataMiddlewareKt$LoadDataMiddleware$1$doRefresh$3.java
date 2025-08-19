package com.ss.android.ugc.aweme.ml.video.channel.middleware;

import X.C0M4N;
import X.C1701930uHU;
import X.C1B38;
import com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$3", f = "LoadDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1B38 $action;
    public final /* synthetic */ C1701930uHU $data;
    public final /* synthetic */ C0M4N $dispatcher;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LoadDataMiddlewareKt$LoadDataMiddleware$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$3(LoadDataMiddlewareKt$LoadDataMiddleware$1 loadDataMiddlewareKt$LoadDataMiddleware$1, C1701930uHU c1701930uHU, C1B38 c1b38, C0M4N c0m4n, Continuation<? super LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$3> continuation) {
        super(2, continuation);
        this.this$0 = loadDataMiddlewareKt$LoadDataMiddleware$1;
        this.$data = c1701930uHU;
        this.$action = c1b38;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$3 loadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$3 = new LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$3(this.this$0, this.$data, this.$action, this.$dispatcher, continuation);
        loadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$3.L$0 = obj;
        return loadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job job;
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            LoadDataMiddlewareKt$LoadDataMiddleware$1 loadDataMiddlewareKt$LoadDataMiddleware$1 = this.this$0;
            MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository = loadDataMiddlewareKt$LoadDataMiddleware$1.LIZ;
            List<C2Model> list = this.$data.LIZJ;
            Job job2 = loadDataMiddlewareKt$LoadDataMiddleware$1.LIZJ;
            if ((job2 != null && job2.isActive()) || ((job = this.this$0.LIZIZ) != null && job.isActive())) {
                z = true;
            } else {
                z = false;
            }
            Job jobLaunchIn = FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(FlowKt.onStart(mLVideoChannelOutFlowRepository.LIZLLL(list, z, this.$action), new LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$3$tempJob$1(this.$dispatcher, null)), new ALambdaS268S0300000_46(this.$action, this.$dispatcher, this.this$0, 32)), new ALambdaS268S0300000_46(this.$action, this.$dispatcher, this.$data, 33)), coroutineScope);
            Job job3 = this.this$0.LIZIZ;
            if (job3 == null || !job3.isActive()) {
                this.this$0.LIZIZ = jobLaunchIn;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
