package com.ss.android.ugc.nimbleworker.task;

import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public class BackgroundTask implements Task {
    public final ResourceType resourceType;
    public final ScheduleType scheduleType;
    public final Worker<?> worker;

    @Override // com.ss.android.ugc.nimbleworker.Task
    public Condition getCondition() {
        return null;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return Task.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public String key() {
        return "";
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public ResourceType getResourceType() {
        return this.resourceType;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public ScheduleType getScheduleType() {
        return this.scheduleType;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public Worker getWorker() {
        return this.worker;
    }

    public BackgroundTask(Worker<?> worker) {
        this(worker, ResourceType.MIXED);
    }

    private ResourceType checkResourceType(ResourceType resourceType) {
        if (resourceType != ResourceType.DIRECT && resourceType != ResourceType.MAIN) {
            return resourceType;
        }
        return ResourceType.MIXED;
    }

    public BackgroundTask(Runnable runnable) {
        this(runnable, ResourceType.MIXED);
    }

    public BackgroundTask(final Runnable runnable, ResourceType resourceType) {
        this(new Worker<Boolean>() { // from class: com.ss.android.ugc.nimbleworker.task.BackgroundTask.1
            @Override // com.ss.android.ugc.nimbleworker.Worker
            public Worker.Result<Boolean> doWork() {
                runnable.run();
                return null;
            }
        }, resourceType);
    }

    public BackgroundTask(Worker<?> worker, ResourceType resourceType) {
        this(worker, ScheduleType.IMMEDIATELY, resourceType);
    }

    public BackgroundTask(Worker<?> worker, ScheduleType scheduleType, ResourceType resourceType) {
        this.worker = worker;
        this.scheduleType = scheduleType;
        this.resourceType = checkResourceType(resourceType);
    }
}
