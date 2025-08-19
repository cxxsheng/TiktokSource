package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1879790yuM;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.VideoExtractFeatureProcessor", f = "VideoExtractFeatureProcessor.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {64, 102}, m = "doAsync", n = {"this", "taskContext", "pipelineContext", "output", "this", "taskContext", "pipelineContext", "output", "resourceId"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "J$0"})
/* loaded from: classes32.dex */
public final class VideoExtractFeatureProcessor$doAsync$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1879790yuM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoExtractFeatureProcessor$doAsync$1(C1879790yuM c1879790yuM, Continuation<? super VideoExtractFeatureProcessor$doAsync$1> continuation) {
        super(continuation);
        this.this$0 = c1879790yuM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, null, this);
    }
}
