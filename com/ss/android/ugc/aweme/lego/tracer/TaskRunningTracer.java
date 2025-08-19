package com.ss.android.ugc.aweme.lego.tracer;

import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.WorkerHelper;

/* loaded from: classes21.dex */
public final class TaskRunningTracer implements WorkerHelper.Tracer {
    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.WorkerHelper.Tracer
    public void end(CacheWrapper cacheWrapper, ScheduleType scheduleType, ResourceType resourceType) {
        ReportHelper.INSTANCE.end(cacheWrapper, scheduleType, resourceType);
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.WorkerHelper.Tracer
    public void start(CacheWrapper cacheWrapper, ScheduleType scheduleType, ResourceType resourceType) {
        ReportHelper.INSTANCE.start(cacheWrapper, scheduleType, resourceType);
    }
}
