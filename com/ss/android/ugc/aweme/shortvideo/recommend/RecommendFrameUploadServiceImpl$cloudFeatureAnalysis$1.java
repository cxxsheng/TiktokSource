package com.ss.android.ugc.aweme.shortvideo.recommend;

import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl", f = "RecommendFrameUploadServiceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {662, 672, 796}, m = "cloudFeatureAnalysis", n = {"this", "key", "resultFileList", "localFeature", Scene.SCENE_SERVICE, "cloudFinish", "startTime", "this", "key", "resultFileList", Scene.SCENE_SERVICE, "cloudFinish", "bachFeature", "startTime", "this", "key", "resultFileList", Scene.SCENE_SERVICE, "cloudFinish", "requestParams", "startTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
/* loaded from: classes32.dex */
public final class RecommendFrameUploadServiceImpl$cloudFeatureAnalysis$1 extends ContinuationImpl {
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
    public RecommendFrameUploadServiceImpl$cloudFeatureAnalysis$1(RecommendFrameUploadServiceImpl recommendFrameUploadServiceImpl, Continuation<? super RecommendFrameUploadServiceImpl$cloudFeatureAnalysis$1> continuation) {
        super(continuation);
        this.this$0 = recommendFrameUploadServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, null, null, this);
    }
}
