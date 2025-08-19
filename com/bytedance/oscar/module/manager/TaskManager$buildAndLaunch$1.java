package com.bytedance.oscar.module.manager;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.oscar.module.manager.TaskManager", f = "TaskManager.kt", i = {0, 0, 0, 0}, l = {172}, m = "buildAndLaunch", n = {"this", "it", "task", "name"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes14.dex */
public final class TaskManager$buildAndLaunch$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TaskManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskManager$buildAndLaunch$1(TaskManager taskManager, Continuation continuation) {
        super(continuation);
        this.this$0 = taskManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
