package com.bytedance.ies.ezpermission.core.task;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezpermission.core.task.ExplainReasonBeforeTask", f = "ExplainReasonBeforeTask.kt", i = {1, 1, 1, 1, 2, 2, 2}, l = {16, 28, MotionEventCompat.AXIS_GENERIC_3, 40}, m = "run", n = {"this", "listener", "$this$run_u24lambda_u248", "callback", "this", "$this$run_u24lambda_u248", "callback"}, s = {"L$0", "L$1", "L$3", "L$4", "L$0", "L$2", "L$3"})
/* loaded from: classes49.dex */
public final class ExplainReasonBeforeTask$run$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ExplainReasonBeforeTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainReasonBeforeTask$run$1(ExplainReasonBeforeTask explainReasonBeforeTask, Continuation<? super ExplainReasonBeforeTask$run$1> continuation) {
        super(continuation);
        this.this$0 = explainReasonBeforeTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
