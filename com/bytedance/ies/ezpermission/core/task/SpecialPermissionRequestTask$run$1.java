package com.bytedance.ies.ezpermission.core.task;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezpermission.core.task.SpecialPermissionRequestTask", f = "SpecialPermissionRequestTask.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {MotionEventCompat.AXIS_GENERIC_2, MotionEventCompat.AXIS_GENERIC_7, 51, 68}, m = "run", n = {"this", "context", "onRequestListener", "grantedPermissions", "globalListener", "listener", "specialPermissions", "toBeRemove", "specialPermission", "this", "context", "onRequestListener", "grantedPermissions", "globalListener", "listener", "specialPermissions", "toBeRemove", "specialPermission", "this", "context", "onRequestListener", "grantedPermissions", "globalListener", "listener", "specialPermissions", "toBeRemove", "specialPermission"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9"})
/* loaded from: classes49.dex */
public final class SpecialPermissionRequestTask$run$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SpecialPermissionRequestTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecialPermissionRequestTask$run$1(SpecialPermissionRequestTask specialPermissionRequestTask, Continuation<? super SpecialPermissionRequestTask$run$1> continuation) {
        super(continuation);
        this.this$0 = specialPermissionRequestTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
