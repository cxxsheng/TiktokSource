package com.ss.android.ugc.nimbleworker.scheduler;

import com.ss.android.ugc.nimbleworker.core.ScheduleContext;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerConfig;

/* loaded from: classes21.dex */
public interface Scheduler {
    long delay(ScheduleContext scheduleContext, CacheWrapper cacheWrapper);

    void reset(SchedulerConfig schedulerConfig);

    long schedule(ScheduleContext scheduleContext, CacheWrapper cacheWrapper);

    void sync(int i);

    void update(SchedulerConfig schedulerConfig);
}
