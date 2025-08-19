package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerDynamic;

/* loaded from: classes21.dex */
public final class ExecutionValue {
    public final SchedulerDynamic dynamic;
    public final long expiration;
    public final long interval;
    public final long intervalExpiration;
    public final int limit;

    public final SchedulerDynamic getDynamic() {
        return this.dynamic;
    }

    public final long getExpiration() {
        return this.expiration;
    }

    public final long getInterval() {
        return this.interval;
    }

    public final long getIntervalExpiration() {
        return this.intervalExpiration;
    }

    public final int getLimit() {
        return this.limit;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExecutionValue{dynamic=");
        sb.append(this.dynamic);
        sb.append(", interval=");
        sb.append(this.interval);
        sb.append(", expiration=");
        sb.append(this.expiration);
        sb.append(", limit=");
        sb.append(this.limit);
        sb.append(", intervalExpiration=");
        sb.append(this.intervalExpiration);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ExecutionValue(SchedulerDynamic schedulerDynamic, long j, long j2, int i, long j3) {
        this.dynamic = schedulerDynamic;
        this.interval = j;
        this.expiration = j2;
        this.limit = i;
        this.intervalExpiration = j3;
    }
}
