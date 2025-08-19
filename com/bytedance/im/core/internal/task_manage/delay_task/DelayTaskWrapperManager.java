package com.bytedance.im.core.internal.task_manage.delay_task;

import com.bytedance.im.core.internal.task_manage.delay_task.tasks.GetConvInfoDelayTaskWrapper;
import com.bytedance.im.core.internal.task_manage.delay_task.tasks.GetConvSubInfoDelayTaskWrapper;
import com.bytedance.im.core.internal.task_manage.delay_task.tasks.LoadMemberDelayTaskWrapper;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DelayTaskWrapperManager extends MultiInstanceBaseObject {
    public final GetConvInfoDelayTaskWrapper a;
    public final GetConvSubInfoDelayTaskWrapper b;
    public final LoadMemberDelayTaskWrapper c;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DelayTaskWrapperManager(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new GetConvInfoDelayTaskWrapper(context);
        this.b = new GetConvSubInfoDelayTaskWrapper(context);
        this.c = new LoadMemberDelayTaskWrapper(context);
    }
}
