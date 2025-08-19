package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository;

import X.C09I5;
import X.C2003007mD;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1", f = "PadMLVideoChannelOutFlowRepository.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends C2003007mD>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Flow $this_transform;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1(Flow flow, Continuation continuation) {
        super(2, continuation);
        this.$this_transform = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1 padMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1 = new PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1(this.$this_transform, continuation);
        padMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1.L$0 = obj;
        return padMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C09I5<? extends C2003007mD>> flowCollector, Continuation<? super Unit> continuation) {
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

    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector<C09I5<? extends C2003007mD>> a;

        @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1$1", f = "PadMLVideoChannelOutFlowRepository.kt", i = {}, l = {234, 245}, m = "emit", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03321 extends ContinuationImpl {
            public int label;
            public /* synthetic */ Object result;

            public C03321(Continuation continuation) {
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
        public final java.lang.Object emit(T r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            /*
                r10 = this;
                boolean r0 = r12 instanceof com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1.AnonymousClass1.C03321
                if (r0 == 0) goto L2a
                r4 = r12
                com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1$1$1 r4 = (com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1.AnonymousClass1.C03321) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L2a
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r2 = 2
                r7 = 1
                if (r0 == 0) goto L30
                if (r0 == r7) goto Lc1
                if (r0 == r2) goto Lc1
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L2a:
                com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1$1$1 r4 = new com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1$1$1
                r4.<init>(r12)
                goto L12
            L30:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.FlowCollector<X.09I5<? extends X.07mD>> r5 = r10.a
                X.09I5 r11 = (X.C09I5) r11
                boolean r0 = r11 instanceof X.C09I9
                if (r0 == 0) goto La8
                X.09I9 r11 = (X.C09I9) r11
                T r0 = r11.LIZIZ
                com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLWatchHistoryResponse r0 = (com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLWatchHistoryResponse) r0
                com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r0.getLogPb()
                if (r0 == 0) goto L4d
                java.lang.String r9 = r0.getImprId()
                if (r9 != 0) goto L4f
            L4d:
                java.lang.String r9 = ""
            L4f:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "loadWatchHistoryData, requestId = "
                r1.append(r0)
                r1.append(r9)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                X.C21331418Td.LIZIZ(r0)
                T r0 = r11.LIZIZ
                com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLWatchHistoryResponse r0 = (com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLWatchHistoryResponse) r0
                java.util.List r6 = r0.LJJLIIIJLJLI()
                if (r6 == 0) goto L87
                java.util.Iterator r8 = r6.iterator()
            L70:
                boolean r0 = r8.hasNext()
                if (r0 == 0) goto L88
                java.lang.Object r2 = r8.next()
                com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
                r2.setRequestId(r9)
                java.lang.String r1 = "pad_card_type"
                java.lang.String r0 = "history_watch"
                r2.putOtherParams(r1, r0)
                goto L70
            L87:
                r6 = 0
            L88:
                X.0Ycn r1 = X.C1972707hK.LIZ
                T r0 = r11.LIZIZ
                com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLWatchHistoryResponse r0 = (com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLWatchHistoryResponse) r0
                com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r0.getLogPb()
                r1.LJII(r0, r9)
                X.09I9 r1 = new X.09I9
                X.07mD r0 = new X.07mD
                r0.<init>(r6)
                r1.<init>(r0)
                r4.label = r7
                java.lang.Object r0 = r5.emit(r1, r4)
                if (r0 != r3) goto Lc4
                return r3
            La8:
                X.09IA r1 = new X.09IA
                java.lang.Exception r0 = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZLLL(r11)
                if (r0 != 0) goto Lb5
                java.lang.Exception r0 = new java.lang.Exception
                r0.<init>()
            Lb5:
                r1.<init>(r0)
                r4.label = r2
                java.lang.Object r0 = r5.emit(r1, r4)
                if (r0 != r3) goto Lc4
                return r3
            Lc1:
                kotlin.ResultKt.throwOnFailure(r1)
            Lc4:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository$loadWatchHistoryData$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
