package com.ss.android.ugc.aweme.ml.video.channel.repository;

import X.C09I5;
import X.C1B3W;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1", f = "MLVideoChannelOutFlowRepository.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends C1B3W>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.BooleanRef $isFirstDidFeed$inlined;
    public final /* synthetic */ PullType $pullType$inlined;
    public final /* synthetic */ Flow $this_transform;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MLVideoChannelOutFlowRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1(Flow flow, Continuation continuation, MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository, PullType pullType, Ref.BooleanRef booleanRef) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = mLVideoChannelOutFlowRepository;
        this.$pullType$inlined = pullType;
        this.$isFirstDidFeed$inlined = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1 mLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1 = new MLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1(this.$this_transform, continuation, this.this$0, this.$pullType$inlined, this.$isFirstDidFeed$inlined);
        mLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1.L$0 = obj;
        return mLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C09I5<? extends C1B3W>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Flow flow = this.$this_transform;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(flowCollector, this.this$0, this.$pullType$inlined, this.$isFirstDidFeed$inlined);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1$1, reason: invalid class name */
    /* loaded from: classes42.dex */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector<C09I5<? extends C1B3W>> a;
        public final /* synthetic */ MLVideoChannelOutFlowRepository b;
        public final /* synthetic */ PullType c;
        public final /* synthetic */ Ref.BooleanRef d;

        @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1$1", f = "MLVideoChannelOutFlowRepository.kt", i = {0, 0, 0, 1}, l = {222, 226, 232}, m = "emit", n = {"this", "result", "$this$loadNetwork_u24lambda_u2417", "result"}, s = {"L$0", "L$1", "L$2", "L$0"})
        /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03361 extends ContinuationImpl {
            public Object L$0;
            public Object L$1;
            public Object L$2;
            public int label;
            public /* synthetic */ Object result;

            public C03361(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        public AnonymousClass1(FlowCollector flowCollector, MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository, PullType pullType, Ref.BooleanRef booleanRef) {
            this.b = mLVideoChannelOutFlowRepository;
            this.c = pullType;
            this.d = booleanRef;
            this.a = flowCollector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x009f A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00ca A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0110  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            /*
                Method dump skipped, instructions count: 287
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
