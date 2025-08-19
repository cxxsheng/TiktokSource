package com.bytedance.bdp.appbase.service.protocol.launch;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class LaunchTaskOptService extends ContextService<BdpAppContext> {
    public Long delayTaskTriggerTs;

    public abstract void delayCPUTask(String str, Function0<Unit> function0);

    public abstract void delayIOTask(String str, Function0<Unit> function0);

    public abstract void delayTask(String str, BdpTask.TaskType taskType, Function0<Unit> function0);

    public abstract void delayTask(String str, Function0<Unit> function0);

    public abstract void delayUITask(String str, Function0<Unit> function0);

    public abstract void onFp();

    public abstract void onLcp();

    public final Long getDelayTaskTriggerTs() {
        return this.delayTaskTriggerTs;
    }

    public final void setDelayTaskTriggerTs(Long l) {
        this.delayTaskTriggerTs = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchTaskOptService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
