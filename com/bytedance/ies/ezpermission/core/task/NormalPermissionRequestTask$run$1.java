package com.bytedance.ies.ezpermission.core.task;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezpermission.core.task.NormalPermissionRequestTask", f = "NormalPermissionRequestTask.kt", i = {0, 0, 0, 0, 0, 0, 2, 2, 2, 2, 2, 2, 2, 3, 3}, l = {MotionEventCompat.AXIS_GENERIC_3, MotionEventCompat.AXIS_GENERIC_13, 50, 60}, m = "run", n = {"this", "resultWrapper", "onRequestListener", "grantedPermissions", "normalPermissions", "group", "this", "resultWrapper", "request", "onRequestListener", "grantedPermissions", "normalPermissions", "group", "this", "request"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$0", "L$1"})
/* loaded from: classes49.dex */
public final class NormalPermissionRequestTask$run$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NormalPermissionRequestTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalPermissionRequestTask$run$1(NormalPermissionRequestTask normalPermissionRequestTask, Continuation<? super NormalPermissionRequestTask$run$1> continuation) {
        super(continuation);
        this.this$0 = normalPermissionRequestTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
