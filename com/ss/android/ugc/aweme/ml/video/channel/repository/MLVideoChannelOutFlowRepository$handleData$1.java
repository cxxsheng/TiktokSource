package com.ss.android.ugc.aweme.ml.video.channel.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository", f = "MLVideoChannelOutFlowRepository.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {562, 650}, m = "handleData", n = {"this", "data", "pullType", "isFirstDidFeed", "this", "pullType", "source", "transformResult", "isFirstDidFeed", "isFirstRequest", "isNoDidPreloadDataUsedt", "pageHasScrolled"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "Z$1", "Z$2"})
/* loaded from: classes42.dex */
public final class MLVideoChannelOutFlowRepository$handleData$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public boolean Z$1;
    public boolean Z$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MLVideoChannelOutFlowRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoChannelOutFlowRepository$handleData$1(MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository, Continuation<? super MLVideoChannelOutFlowRepository$handleData$1> continuation) {
        super(continuation);
        this.this$0 = mLVideoChannelOutFlowRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIZ(null, null, false, this);
    }
}
