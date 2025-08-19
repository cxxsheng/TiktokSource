package com.bytedance.ies.ezpermission.core.task;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezpermission.core.task.SkipNormalPermissionTask", f = "SkipNormalPermissionTask.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {49, 60}, m = "makeSkipNormalPermission", n = {"permissionState", "globalCallback", "beforeNormalPermissionCallback", "normalPermissions", "outerIterator", "group", "iterator", "p", "permissionState", "globalCallback", "beforeNormalPermissionCallback", "normalPermissions", "outerIterator", "group"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes49.dex */
public final class SkipNormalPermissionTask$makeSkipNormalPermission$1 extends ContinuationImpl {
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
    public final /* synthetic */ SkipNormalPermissionTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkipNormalPermissionTask$makeSkipNormalPermission$1(SkipNormalPermissionTask skipNormalPermissionTask, Continuation<? super SkipNormalPermissionTask$makeSkipNormalPermission$1> continuation) {
        super(continuation);
        this.this$0 = skipNormalPermissionTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
