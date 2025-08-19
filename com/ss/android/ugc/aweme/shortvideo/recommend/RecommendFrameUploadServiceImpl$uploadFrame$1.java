package com.ss.android.ugc.aweme.shortvideo.recommend;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl", f = "RecommendFrameUploadServiceImpl.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {589, 600, 602, 618}, m = "uploadFrame", n = {"this", "resultFileList", "stepStartTime", "this", "keyResult", "stepStartTime", "this", "keyResult", "stepStartTime", "this", "zipPathResult", "stepStartTime"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
/* loaded from: classes32.dex */
public final class RecommendFrameUploadServiceImpl$uploadFrame$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RecommendFrameUploadServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFrameUploadServiceImpl$uploadFrame$1(RecommendFrameUploadServiceImpl recommendFrameUploadServiceImpl, Continuation<? super RecommendFrameUploadServiceImpl$uploadFrame$1> continuation) {
        super(continuation);
        this.this$0 = recommendFrameUploadServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJII(null, this);
    }
}
