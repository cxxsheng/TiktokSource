package com.ss.android.ugc.aweme.feed.model.processor;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.model.processor.FTFeedRecommendBigCardProcessor", f = "FTFeedRecommendBigCardProcessor.kt", i = {0, 0, 0, 0}, l = {104, 117}, m = "tryInsertMateRecCard", n = {"this", "context", "tempFeedList", "insertCustomDataList"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes17.dex */
public final class FTFeedRecommendBigCardProcessor$tryInsertMateRecCard$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FTFeedRecommendBigCardProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FTFeedRecommendBigCardProcessor$tryInsertMateRecCard$1(FTFeedRecommendBigCardProcessor fTFeedRecommendBigCardProcessor, Continuation<? super FTFeedRecommendBigCardProcessor$tryInsertMateRecCard$1> continuation) {
        super(continuation);
        this.this$0 = fTFeedRecommendBigCardProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJ(null, null, null, this);
    }
}
