package com.ss.android.ugc.aweme.ml.video.channel.inner;

import X.C09I5;
import X.C1AZL;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$2", f = "MLVideoInnerFlowRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class MLVideoInnerFlowRepository$getImmersionData$2 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends MLViewChannelResponse>>, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MLVideoInnerFlowRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoInnerFlowRepository$getImmersionData$2(MLVideoInnerFlowRepository mLVideoInnerFlowRepository, Continuation<? super MLVideoInnerFlowRepository$getImmersionData$2> continuation) {
        super(2, continuation);
        this.this$0 = mLVideoInnerFlowRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MLVideoInnerFlowRepository$getImmersionData$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends MLViewChannelResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super C09I5<MLViewChannelResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super C09I5<MLViewChannelResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1AZL.LJIILL.LJ(this.this$0.LIZJ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
