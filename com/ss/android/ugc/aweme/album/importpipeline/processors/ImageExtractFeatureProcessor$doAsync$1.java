package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1879780yuL;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.ImageExtractFeatureProcessor", f = "ImageExtractFeatureProcessor.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {107, 235}, m = "doAsync", n = {"this", "taskContext", "pipelineContext", "output", "asset", "resourceId", "taskStartTime", "this", "taskContext", "pipelineContext", "output", "asset", "bitmap", "resourceId", "taskStartTime", "startTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "J$2"})
/* loaded from: classes32.dex */
public final class ImageExtractFeatureProcessor$doAsync$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
    public long J$2;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1879780yuL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageExtractFeatureProcessor$doAsync$1(C1879780yuL c1879780yuL, Continuation<? super ImageExtractFeatureProcessor$doAsync$1> continuation) {
        super(continuation);
        this.this$0 = c1879780yuL;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, null, this);
    }
}
