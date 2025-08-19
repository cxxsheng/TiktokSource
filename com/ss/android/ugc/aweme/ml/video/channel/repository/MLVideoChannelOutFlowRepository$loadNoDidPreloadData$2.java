package com.ss.android.ugc.aweme.ml.video.channel.repository;

import X.C09I9;
import X.C1B3W;
import X.C21331418Td;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadNoDidPreloadData$2", f = "MLVideoChannelOutFlowRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MLVideoChannelOutFlowRepository$loadNoDidPreloadData$2 extends SuspendLambda implements Function3<FlowCollector<? super C09I9<C1B3W>>, Throwable, Continuation<? super Unit>, Object> {
    public int label;

    public MLVideoChannelOutFlowRepository$loadNoDidPreloadData$2(Continuation<? super MLVideoChannelOutFlowRepository$loadNoDidPreloadData$2> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super C09I9<C1B3W>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new MLVideoChannelOutFlowRepository$loadNoDidPreloadData$2(continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C21331418Td.LIZIZ("load cache error! ");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
