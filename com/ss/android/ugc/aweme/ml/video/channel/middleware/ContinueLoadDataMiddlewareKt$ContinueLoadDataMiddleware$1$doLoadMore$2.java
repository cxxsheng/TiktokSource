package com.ss.android.ugc.aweme.ml.video.channel.middleware;

import X.C09I5;
import X.C0M4N;
import X.C1B35;
import X.C1B36;
import X.C1B3B;
import X.C1B3W;
import com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2", f = "ContinueLoadDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0M4N $dispatcher;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1B35 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2(C1B35 c1b35, C0M4N c0m4n, Continuation<? super ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2> continuation) {
        super(2, continuation);
        this.this$0 = c1b35;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2 continueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2 = new ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2(this.this$0, this.$dispatcher, continuation);
        continueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2.L$0 = obj;
        return continueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2$3", f = "ContinueLoadDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super C09I5<? extends C1B3W>>, Throwable, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ C1B35 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(C1B35 c1b35, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.this$0 = c1b35;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends C1B3W>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super C09I5<C1B3W>>) flowCollector, th, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super C09I5<C1B3W>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                if (!(obj2 instanceof CancellationException)) {
                    C1B36 c1b36 = this.this$0.LIZIZ;
                    if (obj2 == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1b36.LIZIZ(new C1B3B(z));
                }
                this.this$0.LIZLLL = null;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            C1B35 c1b35 = this.this$0;
            MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository = c1b35.LIZ;
            mLVideoChannelOutFlowRepository.getClass();
            c1b35.LIZLLL = FlowKt.launchIn(FlowKt.onCompletion(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(mLVideoChannelOutFlowRepository.LJIIJJI(PullType.LOAD_MORE_OUTER), new ALambdaS930S0100000_46(this.$dispatcher, 612)), new ALambdaS930S0100000_46(this.$dispatcher, 613)), new AnonymousClass3(this.this$0, null)), coroutineScope);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
