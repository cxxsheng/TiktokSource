package com.ss.android.ugc.aweme.album.importpipeline.core.v2;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor", f = "SyncProcessor.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {16, MotionEventCompat.AXIS_LTRIGGER, 18}, m = "process$suspendImpl", n = {"$this", "taskContext", "pipelineContext", "deferredList", "processorCallback", "$this", "taskContext", "pipelineContext", "processorCallback", "$this", "processorCallback", "output"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
/* loaded from: classes54.dex */
public final class SyncProcessor$process$1<T> extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SyncProcessor<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncProcessor$process$1(SyncProcessor<T> syncProcessor, Continuation<? super SyncProcessor$process$1> continuation) {
        super(continuation);
        this.this$0 = syncProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SyncProcessor.LJFF(this.this$0, null, null, null, null, this);
    }
}
