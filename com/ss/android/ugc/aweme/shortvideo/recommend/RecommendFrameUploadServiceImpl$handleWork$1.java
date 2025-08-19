package com.ss.android.ugc.aweme.shortvideo.recommend;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl", f = "RecommendFrameUploadServiceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4}, l = {342, 357, 391, 402, 404}, m = "handleWork", n = {"this", "paramsRecommend", "onResult", "onLocalFeatureFinish", "onContentUnderstandingFinish", "resultFileList", "stepStartTime", "this", "paramsRecommend", "onResult", "onLocalFeatureFinish", "onContentUnderstandingFinish", "resultFileList", "stepStartTime", "this", "onResult", "onLocalFeatureFinish", "uploadFrameDeferred", "contentUnderstandingKey", "cloudFeatureDeferred", "this", "onResult", "cloudFeatureDeferred", "localFeatureResult", "localFeatureTimeStamp", "this", "onResult", "localFeatureResult", "zipUriResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes32.dex */
public final class RecommendFrameUploadServiceImpl$handleWork$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RecommendFrameUploadServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFrameUploadServiceImpl$handleWork$1(RecommendFrameUploadServiceImpl recommendFrameUploadServiceImpl, Continuation<? super RecommendFrameUploadServiceImpl$handleWork$1> continuation) {
        super(continuation);
        this.this$0 = recommendFrameUploadServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, null, null, this);
    }
}
