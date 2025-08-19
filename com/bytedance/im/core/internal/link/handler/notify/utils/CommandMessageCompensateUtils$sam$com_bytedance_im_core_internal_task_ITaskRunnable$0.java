package com.bytedance.im.core.internal.link.handler.notify.utils;

import com.bytedance.im.core.internal.task.ITaskRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CommandMessageCompensateUtils$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0 implements ITaskRunnable {
    public final /* synthetic */ Function0 a;

    public CommandMessageCompensateUtils$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(Function0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final /* synthetic */ Object LJLJLLL() {
        return this.a.invoke();
    }
}
