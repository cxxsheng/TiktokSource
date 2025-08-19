package com.bytedance.ies.ezpermission.core.task;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezpermission.core.task.SkipNormalPermissionTask", f = "SkipNormalPermissionTask.kt", i = {1}, l = {18, 26, 28}, m = "run", n = {"this"}, s = {"L$0"})
/* loaded from: classes49.dex */
public final class SkipNormalPermissionTask$run$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SkipNormalPermissionTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkipNormalPermissionTask$run$1(SkipNormalPermissionTask skipNormalPermissionTask, Continuation<? super SkipNormalPermissionTask$run$1> continuation) {
        super(continuation);
        this.this$0 = skipNormalPermissionTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
