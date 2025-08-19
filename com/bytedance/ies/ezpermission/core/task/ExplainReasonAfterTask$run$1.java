package com.bytedance.ies.ezpermission.core.task;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezpermission.core.task.ExplainReasonAfterTask", f = "ExplainReasonAfterTask.kt", i = {1, 1, 1, 1, 2, 2, 2}, l = {15, GsonReflectExperiment.GSON_REDEX_CACHE_NEED, 32, MotionEventCompat.AXIS_GENERIC_6, MotionEventCompat.AXIS_GENERIC_11}, m = "run", n = {"this", "globalListener", "listener", "$this$run_u24lambda_u246", "this", "listener", "$this$run_u24lambda_u246"}, s = {"L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$3"})
/* loaded from: classes49.dex */
public final class ExplainReasonAfterTask$run$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ExplainReasonAfterTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainReasonAfterTask$run$1(ExplainReasonAfterTask explainReasonAfterTask, Continuation<? super ExplainReasonAfterTask$run$1> continuation) {
        super(continuation);
        this.this$0 = explainReasonAfterTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
