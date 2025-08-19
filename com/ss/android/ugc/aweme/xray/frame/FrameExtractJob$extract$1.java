package com.ss.android.ugc.aweme.xray.frame;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xray.frame.FrameExtractJob", f = "FrameExtractJob.kt", i = {0, 0, 0, 1, 1, 1}, l = {MotionEventCompat.AXIS_GENERIC_5, MotionEventCompat.AXIS_GENERIC_13}, m = "extract", n = {"this", "frameExtractParams", "extractStartTime", "this", "frameExtractParams", "extractFinishTime"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
/* loaded from: classes32.dex */
public final class FrameExtractJob$extract$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FrameExtractJob this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameExtractJob$extract$1(FrameExtractJob frameExtractJob, Continuation<? super FrameExtractJob$extract$1> continuation) {
        super(continuation);
        this.this$0 = frameExtractJob;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
