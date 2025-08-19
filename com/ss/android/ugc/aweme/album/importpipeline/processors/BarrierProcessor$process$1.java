package com.ss.android.ugc.aweme.album.importpipeline.processors;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierProcessor", f = "BarrierProcessor.kt", i = {0, 1, 1}, l = {MotionEventCompat.AXIS_GAS, 24}, m = "process", n = {"this", "this", "output"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes54.dex */
public final class BarrierProcessor$process$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BarrierProcessor<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarrierProcessor$process$1(BarrierProcessor<T> barrierProcessor, Continuation<? super BarrierProcessor$process$1> continuation) {
        super(continuation);
        this.this$0 = barrierProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, null, this);
    }
}
