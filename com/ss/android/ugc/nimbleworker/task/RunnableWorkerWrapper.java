package com.ss.android.ugc.nimbleworker.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;

/* loaded from: classes21.dex */
public class RunnableWorkerWrapper extends CacheWrapper {
    public CallbackRunnable _d_p;
    public final ResourceType resourceType;
    public final ScheduleType scheduleType;
    public final Worker worker;

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public Condition getTaskCondition() {
        return null;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public String key() {
        return "";
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public ResourceType getTaskResourceType() {
        return this.resourceType;
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public ScheduleType getTaskScheduleType() {
        return this.scheduleType;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public Worker getWorker() {
        return this.worker;
    }

    @Override // com.ss.android.ugc.nimbleworker.task.Delegate
    public String getDelegatedName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.worker.getClass().getName());
        sb.append("@");
        sb.append(this.worker.hashCode());
        return StringBuilderCache.release(sb);
    }

    public static CacheWrapper get(Worker worker, ScheduleType scheduleType, ResourceType resourceType) {
        return new RunnableWorkerWrapper(worker, scheduleType, resourceType);
    }

    public RunnableWorkerWrapper(Worker worker, ScheduleType scheduleType, ResourceType resourceType) {
        this.worker = worker;
        this.scheduleType = scheduleType;
        this.resourceType = resourceType;
    }
}
