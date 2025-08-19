package com.ss.android.ugc.aweme.album.importpipeline.core.v2;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor", f = "AsyncProcessor.kt", i = {0, 0, 0, 0, 0}, l = {21, 24}, m = "process$suspendImpl", n = {"$this", "taskContext", "pipelineContext", "deferredList", "processorCallback"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes54.dex */
public final class AsyncProcessor$process$1<T> extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AsyncProcessor<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncProcessor$process$1(AsyncProcessor<T> asyncProcessor, Continuation<? super AsyncProcessor$process$1> continuation) {
        super(continuation);
        this.this$0 = asyncProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AsyncProcessor.LJFF(this.this$0, null, null, null, null, this);
    }
}
