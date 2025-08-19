package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository;

import X.C09I5;
import X.C2034307rG;
import androidx.core.view.MotionEventCompat;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1", f = "PadMLVideoChannelOutFlowRepository.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends C2034307rG>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Flow $this_transform;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1(Flow flow, Continuation continuation) {
        super(2, continuation);
        this.$this_transform = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1 padMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1 = new PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1(this.$this_transform, continuation);
        padMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1.L$0 = obj;
        return padMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C09I5<? extends C2034307rG>> flowCollector, Continuation<? super Unit> continuation) {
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(flowCollector);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector<C09I5<? extends C2034307rG>> a;

        @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1$1", f = "PadMLVideoChannelOutFlowRepository.kt", i = {}, l = {221, 233}, m = "emit", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03311 extends ContinuationImpl {
            public int label;
            public /* synthetic */ Object result;

            public C03311(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        public AnonymousClass1(FlowCollector flowCollector) {
            this.a = flowCollector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1.AnonymousClass1.C03311
                if (r0 == 0) goto L2a
                r7 = r11
                com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1$1$1 r7 = (com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1.AnonymousClass1.C03311) r7
                int r2 = r7.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L2a
                int r2 = r2 - r1
                r7.label = r2
            L12:
                java.lang.Object r1 = r7.result
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                r2 = 2
                r8 = 1
                if (r0 == 0) goto L30
                if (r0 == r8) goto L79
                if (r0 == r2) goto L79
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L2a:
                com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1$1$1 r7 = new com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1$1$1
                r7.<init>(r11)
                goto L12
            L30:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.FlowCollector<X.09I5<? extends X.07rG>> r5 = r9.a
                X.09I5 r10 = (X.C09I5) r10
                boolean r0 = r10 instanceof X.C09I9
                if (r0 == 0) goto L60
                X.09I9 r4 = new X.09I9
                X.07rG r3 = new X.07rG
                X.09I9 r10 = (X.C09I9) r10
                T r0 = r10.LIZIZ
                com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLRecommendUserResponse r0 = (com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLRecommendUserResponse) r0
                java.util.List r2 = r0.getUserList()
                T r0 = r10.LIZIZ
                com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLRecommendUserResponse r0 = (com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLRecommendUserResponse) r0
                long r0 = r0.getOffset()
                r3.<init>(r2, r0)
                r4.<init>(r3)
                r7.label = r8
                java.lang.Object r0 = r5.emit(r4, r7)
                if (r0 != r6) goto L7c
                return r6
            L60:
                X.09IA r1 = new X.09IA
                java.lang.Exception r0 = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZLLL(r10)
                if (r0 != 0) goto L6d
                java.lang.Exception r0 = new java.lang.Exception
                r0.<init>()
            L6d:
                r1.<init>(r0)
                r7.label = r2
                java.lang.Object r0 = r5.emit(r1, r7)
                if (r0 != r6) goto L7c
                return r6
            L79:
                kotlin.ResultKt.throwOnFailure(r1)
            L7c:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
