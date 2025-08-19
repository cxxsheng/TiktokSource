package com.ss.android.ugc.aweme.ml.video.channel.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository", f = "MLVideoChannelOutFlowRepository.kt", i = {0, 0}, l = {482}, m = "cacheIsInvalid", n = {"hasInvisible", "$this$cacheIsInvalid_u24lambda_u241"}, s = {"L$0", "L$1"})
/* loaded from: classes42.dex */
public final class MLVideoChannelOutFlowRepository$cacheIsInvalid$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MLVideoChannelOutFlowRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoChannelOutFlowRepository$cacheIsInvalid$1(MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository, Continuation<? super MLVideoChannelOutFlowRepository$cacheIsInvalid$1> continuation) {
        super(continuation);
        this.this$0 = mLVideoChannelOutFlowRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
