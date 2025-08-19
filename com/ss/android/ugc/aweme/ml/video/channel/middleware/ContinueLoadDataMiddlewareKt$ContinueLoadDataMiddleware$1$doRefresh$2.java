package com.ss.android.ugc.aweme.ml.video.channel.middleware;

import X.C09I5;
import X.C0M4N;
import X.C1701930uHU;
import X.C1B35;
import X.C1B36;
import X.C1B38;
import X.C1B3C;
import X.C1B3Q;
import X.C1B3W;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2", f = "ContinueLoadDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1B38 $action;
    public final /* synthetic */ C1701930uHU $data;
    public final /* synthetic */ C0M4N $dispatcher;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1B35 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2(C1B35 c1b35, C1701930uHU c1701930uHU, C1B38 c1b38, C0M4N c0m4n, Continuation<? super ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2> continuation) {
        super(2, continuation);
        this.this$0 = c1b35;
        this.$data = c1701930uHU;
        this.$action = c1b38;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2 continueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2 = new ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2(this.this$0, this.$data, this.$action, this.$dispatcher, continuation);
        continueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2.L$0 = obj;
        return continueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2$1", f = "ContinueLoadDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends C1B3W>>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0M4N $dispatcher;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0M4N c0m4n, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dispatcher = c0m4n;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$dispatcher, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends C1B3W>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super C09I5<C1B3W>>) flowCollector, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super C09I5<C1B3W>> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$dispatcher.wM(new C1B3Q(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2$4", f = "ContinueLoadDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super C09I5<? extends C1B3W>>, Throwable, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ C1B35 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(C1B35 c1b35, Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
            this.this$0 = c1b35;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends C1B3W>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super C09I5<C1B3W>>) flowCollector, th, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super C09I5<C1B3W>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, continuation);
            anonymousClass4.L$0 = th;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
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
                    c1b36.LIZIZ(new C1B3C(z));
                }
                this.this$0.LIZJ = null;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0069  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            if (r0 != 0) goto L6b
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r7 = r9.L$0
            kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            X.1B35 r6 = r9.this$0
            com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository r3 = r6.LIZ
            X.0uHU r0 = r9.$data
            java.util.List<com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model> r2 = r0.LIZJ
            kotlinx.coroutines.Job r0 = r6.LIZLLL
            if (r0 == 0) goto L69
            boolean r0 = r0.isActive()
            r1 = 1
            if (r0 != r1) goto L69
        L21:
            X.1B38 r0 = r9.$action
            kotlinx.coroutines.flow.Flow r2 = r3.LIZLLL(r2, r1, r0)
            com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2$1 r1 = new com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2$1
            X.0M4N r0 = r9.$dispatcher
            r8 = 0
            r1.<init>(r0, r8)
            kotlinx.coroutines.flow.Flow r5 = kotlinx.coroutines.flow.FlowKt.onStart(r2, r1)
            kotlin.jvm.internal.ALambdaS268S0300000_46 r4 = new kotlin.jvm.internal.ALambdaS268S0300000_46
            X.1B38 r3 = r9.$action
            X.0M4N r2 = r9.$dispatcher
            X.1B35 r1 = r9.this$0
            r0 = 30
            r4.<init>(r3, r2, r1, r0)
            kotlinx.coroutines.flow.Flow r5 = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(r5, r4)
            kotlin.jvm.internal.ALambdaS268S0300000_46 r4 = new kotlin.jvm.internal.ALambdaS268S0300000_46
            X.1B38 r3 = r9.$action
            X.0M4N r2 = r9.$dispatcher
            X.0uHU r1 = r9.$data
            r0 = 31
            r4.<init>(r3, r2, r1, r0)
            kotlinx.coroutines.flow.Flow r2 = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(r5, r4)
            com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2$4 r1 = new com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2$4
            X.1B35 r0 = r9.this$0
            r1.<init>(r0, r8)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.onCompletion(r2, r1)
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.flow.FlowKt.launchIn(r0, r7)
            r6.LIZJ = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L69:
            r1 = 0
            goto L21
        L6b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
