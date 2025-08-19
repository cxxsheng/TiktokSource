package com.ss.android.ugc.aweme.lego.tracer;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.WorkerHelper;

/* loaded from: classes21.dex */
public final class LogTracer implements WorkerHelper.Tracer {
    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.WorkerHelper.Tracer
    public void end(CacheWrapper cacheWrapper, ScheduleType scheduleType, ResourceType resourceType) {
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.WorkerHelper.Tracer
    public void start(CacheWrapper cacheWrapper, ScheduleType scheduleType, ResourceType resourceType) {
        String strKey;
        String delegatedName;
        String strName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task: ");
        String strName2 = null;
        if (cacheWrapper != null) {
            strKey = cacheWrapper.key();
        } else {
            strKey = null;
        }
        sb.append(strKey);
        sb.append(", ");
        if (cacheWrapper != null) {
            delegatedName = cacheWrapper.getDelegatedName();
        } else {
            delegatedName = null;
        }
        sb.append(delegatedName);
        sb.append(", schedule: ");
        if (scheduleType != null) {
            strName = scheduleType.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        sb.append(", resource: ");
        if (resourceType != null) {
            strName2 = resourceType.name();
        }
        sb.append(strName2);
        StringBuilderCache.release(sb);
    }
}
