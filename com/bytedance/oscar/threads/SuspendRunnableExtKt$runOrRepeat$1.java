package com.bytedance.oscar.threads;

import X.C856750XcU;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.oscar.threads.SuspendRunnableExtKt", f = "SuspendRunnableExt.kt", i = {0, 1, 2, 3, 4}, l = {9, 16, MotionEventCompat.AXIS_GAS, 26, 29}, m = "runOrRepeat", n = {"$this$runOrRepeat", "$this$runOrRepeat", "$this$runOrRepeat", "$this$runOrRepeat", "$this$runOrRepeat"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes14.dex */
public final class SuspendRunnableExtKt$runOrRepeat$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public SuspendRunnableExtKt$runOrRepeat$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C856750XcU.LIZ(null, this);
    }
}
