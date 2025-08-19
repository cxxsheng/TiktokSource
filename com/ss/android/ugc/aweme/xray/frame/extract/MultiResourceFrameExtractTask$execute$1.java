package com.ss.android.ugc.aweme.xray.frame.extract;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xray.frame.extract.MultiResourceFrameExtractTask", f = "MultiResourceFrameExtractTask.kt", i = {0, 0, 1, 1}, l = {MotionEventCompat.AXIS_GENERIC_6, MotionEventCompat.AXIS_GENERIC_11, 51}, m = "execute", n = {"this", "results", "this", "results"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes32.dex */
public final class MultiResourceFrameExtractTask$execute$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MultiResourceFrameExtractTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiResourceFrameExtractTask$execute$1(MultiResourceFrameExtractTask multiResourceFrameExtractTask, Continuation<? super MultiResourceFrameExtractTask$execute$1> continuation) {
        super(continuation);
        this.this$0 = multiResourceFrameExtractTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
