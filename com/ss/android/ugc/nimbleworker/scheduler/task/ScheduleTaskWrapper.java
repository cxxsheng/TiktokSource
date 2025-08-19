package com.ss.android.ugc.nimbleworker.scheduler.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper;
import com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl;
import com.ss.android.ugc.nimbleworker.task.Delegate;

/* loaded from: classes21.dex */
public class ScheduleTaskWrapper extends CacheWrapper {
    public CallbackRunnable _d_p;
    public final String delegatedName;
    public final int order;
    public final SerialControl serial;
    public final Task task;

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper, com.ss.android.ugc.nimbleworker.task.Serial
    public SerialControl getSerial() {
        return this.serial;
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public int getTaskOrder() {
        return this.order;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public Worker getWorker() {
        return this.task.getWorker();
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public String key() {
        return this.task.key();
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper, com.ss.android.ugc.nimbleworker.Task
    public int getPriority() {
        return this.task.getPriority() + ScheduleTaskHelper.getInstance().getPriorityOffset(this.task.key());
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public Condition getTaskCondition() {
        Condition condition = ScheduleTaskHelper.getInstance().getCondition(this.task.key());
        if (condition != null) {
            return condition;
        }
        return this.task.getCondition();
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public ResourceType getTaskResourceType() {
        ResourceType resourceType = ScheduleTaskHelper.getInstance().getResourceType(this.task.key());
        if (resourceType != null) {
            return resourceType;
        }
        return this.task.getResourceType();
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public ScheduleType getTaskScheduleType() {
        ScheduleType scheduleType = ScheduleTaskHelper.getInstance().getScheduleType(this.task.key());
        if (scheduleType != null) {
            return scheduleType;
        }
        return this.task.getScheduleType();
    }

    @Override // com.ss.android.ugc.nimbleworker.task.Delegate
    public String getDelegatedName() {
        String str = this.delegatedName;
        if (str != null) {
            return str;
        }
        Task task = this.task;
        if (task instanceof Delegate) {
            return ((Delegate) task).getDelegatedName();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.task.getClass().getName());
        sb.append("@");
        sb.append(this.task.hashCode());
        return StringBuilderCache.release(sb);
    }

    public ScheduleTaskWrapper(Task task, SerialControl serialControl, int i, String str) {
        this.task = task;
        this.serial = serialControl;
        this.order = i;
        this.delegatedName = str;
    }
}
