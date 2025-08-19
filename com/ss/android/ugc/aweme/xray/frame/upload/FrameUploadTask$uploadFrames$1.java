package com.ss.android.ugc.aweme.xray.frame.upload;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask", f = "FrameUploadTask.kt", i = {0, 0}, l = {80}, m = "uploadFrames", n = {"onFailed", "zipUri"}, s = {"L$0", "L$1"})
/* loaded from: classes24.dex */
public final class FrameUploadTask$uploadFrames$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FrameUploadTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameUploadTask$uploadFrames$1(FrameUploadTask frameUploadTask, Continuation<? super FrameUploadTask$uploadFrames$1> continuation) {
        super(continuation);
        this.this$0 = frameUploadTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, 0L, null, this);
    }
}
