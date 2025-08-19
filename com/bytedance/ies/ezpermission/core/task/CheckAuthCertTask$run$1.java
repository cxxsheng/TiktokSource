package com.bytedance.ies.ezpermission.core.task;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezpermission.core.task.CheckAuthCertTask", f = "CheckAuthCertTask.kt", i = {1, 1}, l = {MotionEventCompat.AXIS_LTRIGGER, 26, 48}, m = "run", n = {"this", "request"}, s = {"L$0", "L$1"})
/* loaded from: classes49.dex */
public final class CheckAuthCertTask$run$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CheckAuthCertTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckAuthCertTask$run$1(CheckAuthCertTask checkAuthCertTask, Continuation<? super CheckAuthCertTask$run$1> continuation) {
        super(continuation);
        this.this$0 = checkAuthCertTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
