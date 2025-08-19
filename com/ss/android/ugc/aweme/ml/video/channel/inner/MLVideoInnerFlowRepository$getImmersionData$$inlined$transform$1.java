package com.ss.android.ugc.aweme.ml.video.channel.inner;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1", f = "MLVideoInnerFlowRepository.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends Aweme>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PullType $pullType$inlined;
    public final /* synthetic */ Flow $this_transform;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MLVideoInnerFlowRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1(Flow flow, Continuation continuation, MLVideoInnerFlowRepository mLVideoInnerFlowRepository, PullType pullType) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = mLVideoInnerFlowRepository;
        this.$pullType$inlined = pullType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1 mLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1 = new MLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1(this.$this_transform, continuation, this.this$0, this.$pullType$inlined);
        mLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1.L$0 = obj;
        return mLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super List<? extends Aweme>> flowCollector, Continuation<? super Unit> continuation) {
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(flowCollector, this.this$0, this.$pullType$inlined);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1$1, reason: invalid class name */
    /* loaded from: classes42.dex */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector<List<? extends Aweme>> a;
        public final /* synthetic */ MLVideoInnerFlowRepository b;
        public final /* synthetic */ PullType c;

        @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1$1", f = "MLVideoInnerFlowRepository.kt", i = {}, l = {271, 275}, m = "emit", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C03291 extends ContinuationImpl {
            public int label;
            public /* synthetic */ Object result;

            public C03291(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        public AnonymousClass1(FlowCollector flowCollector, MLVideoInnerFlowRepository mLVideoInnerFlowRepository, PullType pullType) {
            this.b = mLVideoInnerFlowRepository;
            this.c = pullType;
            this.a = flowCollector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            /*
                Method dump skipped, instructions count: 368
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
