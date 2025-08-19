package com.ss.android.ugc.nimbleworker.core.job;

import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.core.PreparedTaskCache;
import com.ss.android.ugc.nimbleworker.core.ScheduleManager;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes21.dex */
public class RescheduleJob implements Job {
    public final Set<Integer> ids;
    public final ScheduleManager manager;
    public final PreparedTaskCache taskCache;

    @Override // com.ss.android.ugc.nimbleworker.core.job.Job
    public void doWork() {
        PreparedTaskCache.Selector<CacheWrapper> selector = new PreparedTaskCache.Selector<CacheWrapper>() { // from class: com.ss.android.ugc.nimbleworker.core.job.RescheduleJob.1
            @Override // com.ss.android.ugc.nimbleworker.core.PreparedTaskCache.Selector
            public boolean select(CacheWrapper cacheWrapper) {
                return RescheduleJob.this.ids.contains(Integer.valueOf(cacheWrapper.getReschedule()));
            }
        };
        ArrayList arrayList = new ArrayList();
        for (ScheduleType scheduleType : ScheduleType.ScheduleTypeCache.values()) {
            arrayList.addAll(this.taskCache.getAndRemoveTasks(scheduleType, selector));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.manager.executeEnqueue((CacheWrapper) it.next());
        }
    }

    public RescheduleJob(ScheduleManager scheduleManager, Set<Integer> set, PreparedTaskCache preparedTaskCache) {
        this.manager = scheduleManager;
        this.ids = set;
        this.taskCache = preparedTaskCache;
    }
}
