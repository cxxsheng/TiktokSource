package com.ss.android.ugc.nimbleworker.stage.task;

import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.stage.StageOrder;
import com.ss.android.ugc.nimbleworker.task.Delegate;

/* loaded from: classes21.dex */
public class StageTaskWrapper implements Task, StageOrder, Delegate {
    public final int order;
    public final Task task;

    @Override // com.ss.android.ugc.nimbleworker.stage.StageOrder
    public int getOrder() {
        return this.order;
    }

    public Task getTask() {
        return this.task;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public Condition getCondition() {
        return this.task.getCondition();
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
    public ScheduleType getScheduleType() {
        return this.task.getScheduleType();
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public Worker getWorker() {
        return this.task.getWorker();
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public String key() {
        return this.task.key();
    }

    @Override // com.ss.android.ugc.nimbleworker.task.Delegate
    public String getDelegatedName() {
        Task task = this.task;
        if (task instanceof Delegate) {
            return ((Delegate) task).getDelegatedName();
        }
        return task.getClass().getName();
    }

    public StageTaskWrapper(Task task, int i) {
        this.task = task;
        this.order = i;
    }
}
