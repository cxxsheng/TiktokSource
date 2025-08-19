package com.ss.android.ugc.aweme.ml.video.channel.repository;

import X.C09I5;
import X.C1B3W;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadUnconsumedData$1", f = "MLVideoChannelOutFlowRepository.kt", i = {0, 0}, l = {255, 257, 267}, m = "invokeSuspend", n = {"$this$flow", "unconsumed"}, s = {"L$0", "L$1"})
/* loaded from: classes42.dex */
public final class MLVideoChannelOutFlowRepository$loadUnconsumedData$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends C1B3W>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C2Model> $list;
    public final /* synthetic */ boolean $withNetwork;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ MLVideoChannelOutFlowRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MLVideoChannelOutFlowRepository$loadUnconsumedData$1(MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository, List<? extends C2Model> list, boolean z, Continuation<? super MLVideoChannelOutFlowRepository$loadUnconsumedData$1> continuation) {
        super(2, continuation);
        this.this$0 = mLVideoChannelOutFlowRepository;
        this.$list = list;
        this.$withNetwork = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MLVideoChannelOutFlowRepository$loadUnconsumedData$1 mLVideoChannelOutFlowRepository$loadUnconsumedData$1 = new MLVideoChannelOutFlowRepository$loadUnconsumedData$1(this.this$0, this.$list, this.$withNetwork, continuation);
        mLVideoChannelOutFlowRepository$loadUnconsumedData$1.L$0 = obj;
        return mLVideoChannelOutFlowRepository$loadUnconsumedData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends C1B3W>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super C09I5<C1B3W>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super C09I5<C1B3W>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadUnconsumedData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
