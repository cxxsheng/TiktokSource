package com.ss.android.ugc.aweme.lego.business.dynamic;

import com.ss.android.ugc.aweme.lego.condition.BootFinishCondition;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public class DynamicToBootFinish implements Task {
    public final Task<?> task;

    @Override // com.ss.android.ugc.nimbleworker.Task
    public Condition getCondition() {
        return BootFinishCondition.INSTANCE;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public ScheduleType getScheduleType() {
        return ScheduleType.NORMAL_DEFAULT;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public int getPriority() {
        return this.task.getPriority();
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public ResourceType getResourceType() {
        return this.task.getResourceType();
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public Worker getWorker() {
        return this.task.getWorker();
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public String key() {
        return this.task.key();
    }

    public DynamicToBootFinish(Task<?> task) {
        this.task = task;
    }
}
