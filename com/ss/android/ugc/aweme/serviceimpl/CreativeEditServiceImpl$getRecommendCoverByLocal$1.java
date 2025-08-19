package com.ss.android.ugc.aweme.serviceimpl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl", f = "CreativeEditServiceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {757, 890, 927, 1029}, m = "getRecommendCoverByLocal", n = {"this", "session", "createId", "destroyVE", "callback", "scope", "duration", "videoWidth", "videoHeight", "this", "session", "createId", "destroyVE", "callback", "scope", "realDuration", "mobBean", "thumbTimeStamp", "thumbIndexScorePair", "videoWidth", "videoHeight", "extractWidth", "extractHeight", "this", "createId", "callback", "scope", "realDuration", "mobBean", "recommendCoverBean", "recommendTimeStampForAlg", "videoWidth", "videoHeight"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1"})
/* loaded from: classes11.dex */
public final class CreativeEditServiceImpl$getRecommendCoverByLocal$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CreativeEditServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeEditServiceImpl$getRecommendCoverByLocal$1(CreativeEditServiceImpl creativeEditServiceImpl, Continuation<? super CreativeEditServiceImpl$getRecommendCoverByLocal$1> continuation) {
        super(continuation);
        this.this$0 = creativeEditServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJLIIIIJ(null, 0, 0, 0, null, null, null, null, this);
    }
}
