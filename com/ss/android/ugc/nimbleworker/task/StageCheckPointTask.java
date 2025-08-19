package com.ss.android.ugc.nimbleworker.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;

/* loaded from: classes21.dex */
public class StageCheckPointTask extends CacheWrapper {
    public CallbackRunnable _d_p;
    public final int order;

    @Override // com.ss.android.ugc.nimbleworker.task.Delegate
    public String getDelegatedName() {
        return null;
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public Condition getTaskCondition() {
        return null;
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public ResourceType getTaskResourceType() {
        return null;
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public ScheduleType getTaskScheduleType() {
        return null;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public Worker getWorker() {
        return null;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public String key() {
        return null;
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public int getTaskOrder() {
        return this.order;
    }

    public StageCheckPointTask(int i) {
        this.order = i;
    }
}
