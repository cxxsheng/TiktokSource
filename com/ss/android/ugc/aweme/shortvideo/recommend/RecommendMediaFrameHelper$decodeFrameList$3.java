package com.ss.android.ugc.aweme.shortvideo.recommend;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendMediaFrameHelper", f = "RecommendMediaFrameHelper.kt", i = {0, 0, 0, 0, 0}, l = {113}, m = "decodeFrameList", n = {"videoList", "resultTimes", "resultMap", "index", "resultFileList"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes32.dex */
public final class RecommendMediaFrameHelper$decodeFrameList$3 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RecommendMediaFrameHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendMediaFrameHelper$decodeFrameList$3(RecommendMediaFrameHelper recommendMediaFrameHelper, Continuation<? super RecommendMediaFrameHelper$decodeFrameList$3> continuation) {
        super(continuation);
        this.this$0 = recommendMediaFrameHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, 0L, 0L, this);
    }
}
