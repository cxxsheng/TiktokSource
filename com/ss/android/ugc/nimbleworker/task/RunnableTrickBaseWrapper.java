package com.ss.android.ugc.nimbleworker.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper;

/* loaded from: classes21.dex */
public abstract class RunnableTrickBaseWrapper extends CacheWrapper implements Worker {
    public CallbackRunnable _d_p;
    public final String key;

    @Override // com.ss.android.ugc.nimbleworker.Task
    public Worker getWorker() {
        return this;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public String key() {
        return this.key;
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper, com.ss.android.ugc.nimbleworker.Task
    public int getPriority() {
        return ScheduleTaskHelper.getInstance().getPriorityOffset(this.key);
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public Condition getTaskCondition() {
        return ScheduleTaskHelper.getInstance().getCondition(this.key);
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public ResourceType getTaskResourceType() {
        ResourceType resourceType = ScheduleTaskHelper.getInstance().getResourceType(this.key);
        if (resourceType != null) {
            return resourceType;
        }
        return ResourceType.DIRECT;
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public ScheduleType getTaskScheduleType() {
        ScheduleType scheduleType = ScheduleTaskHelper.getInstance().getScheduleType(this.key);
        if (scheduleType != null) {
            return scheduleType;
        }
        return ScheduleType.IMMEDIATELY;
    }

    public RunnableTrickBaseWrapper(String str) {
        this.key = str;
    }
}
