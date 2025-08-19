package com.ss.android.ugc.aweme.shortvideo.recommend;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl", f = "RecommendFrameUploadServiceImpl.kt", i = {}, l = {640}, m = "localFeatureAnalysis", n = {}, s = {})
/* loaded from: classes32.dex */
public final class RecommendFrameUploadServiceImpl$localFeatureAnalysis$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RecommendFrameUploadServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFrameUploadServiceImpl$localFeatureAnalysis$1(RecommendFrameUploadServiceImpl recommendFrameUploadServiceImpl, Continuation<? super RecommendFrameUploadServiceImpl$localFeatureAnalysis$1> continuation) {
        super(continuation);
        this.this$0 = recommendFrameUploadServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, this);
    }
}
