package com.ss.android.ugc.aweme.xray.frame;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xray.frame.FrameExtractJob", f = "FrameExtractJob.kt", i = {0}, l = {195}, m = "uploadFrames", n = {"extractResult"}, s = {"L$0"})
/* loaded from: classes32.dex */
public final class FrameExtractJob$uploadFrames$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FrameExtractJob this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameExtractJob$uploadFrames$1(FrameExtractJob frameExtractJob, Continuation<? super FrameExtractJob$uploadFrames$1> continuation) {
        super(continuation);
        this.this$0 = frameExtractJob;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, null, this);
    }
}
