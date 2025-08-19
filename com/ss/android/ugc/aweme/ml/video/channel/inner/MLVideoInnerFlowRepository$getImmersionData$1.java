package com.ss.android.ugc.aweme.ml.video.channel.inner;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository", f = "MLVideoInnerFlowRepository.kt", i = {}, l = {113}, m = "getImmersionData", n = {}, s = {})
/* loaded from: classes42.dex */
public final class MLVideoInnerFlowRepository$getImmersionData$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MLVideoInnerFlowRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoInnerFlowRepository$getImmersionData$1(MLVideoInnerFlowRepository mLVideoInnerFlowRepository, Continuation<? super MLVideoInnerFlowRepository$getImmersionData$1> continuation) {
        super(continuation);
        this.this$0 = mLVideoInnerFlowRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, 0, this);
    }
}
