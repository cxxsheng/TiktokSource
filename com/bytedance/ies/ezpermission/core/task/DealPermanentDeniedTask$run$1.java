package com.bytedance.ies.ezpermission.core.task;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezpermission.core.task.DealPermanentDeniedTask", f = "DealPermanentDeniedTask.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {MotionEventCompat.AXIS_GENERIC_4, 40, 61, 77}, m = "run", n = {"this", "globalPermanentDeniedListener", "permanentDeniedListener", "permissionState", "deniedPermissions", "permanentDeniedPermissions", "this", "permanentDeniedListener", "permissionState", "deniedPermissions", "permanentDeniedPermissions", "this", "permissionState", "deniedPermissions", "permanentDeniedPermissions"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes49.dex */
public final class DealPermanentDeniedTask$run$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DealPermanentDeniedTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DealPermanentDeniedTask$run$1(DealPermanentDeniedTask dealPermanentDeniedTask, Continuation<? super DealPermanentDeniedTask$run$1> continuation) {
        super(continuation);
        this.this$0 = dealPermanentDeniedTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
