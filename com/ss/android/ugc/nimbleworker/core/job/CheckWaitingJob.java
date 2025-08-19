package com.ss.android.ugc.nimbleworker.core.job;

import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.core.PreparedTaskCache;

/* loaded from: classes21.dex */
public class CheckWaitingJob implements Job {
    public final PreparedTaskCache taskCache;

    @Override // com.ss.android.ugc.nimbleworker.core.job.Job
    public void doWork() {
        for (ScheduleType scheduleType : ScheduleType.ScheduleTypeCache.values()) {
            this.taskCache.changeNoWaitingTasks(scheduleType);
        }
    }

    public CheckWaitingJob(PreparedTaskCache preparedTaskCache) {
        this.taskCache = preparedTaskCache;
    }
}
