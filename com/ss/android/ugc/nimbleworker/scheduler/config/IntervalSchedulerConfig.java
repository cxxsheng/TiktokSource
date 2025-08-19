package com.ss.android.ugc.nimbleworker.scheduler.config;

/* loaded from: classes21.dex */
public class IntervalSchedulerConfig implements SchedulerConfig {
    public final SchedulerDynamic dynamic;
    public final long expiration;
    public final long interval;
    public final long intervalExpiration;
    public final int limit;
    public final String scene;

    public IntervalSchedulerConfig(String str, SchedulerDynamic schedulerDynamic, long j, long j2, int i, long j3) {
        this.scene = str;
        this.dynamic = schedulerDynamic;
        this.interval = j;
        this.expiration = j2;
        this.limit = i;
        this.intervalExpiration = j3;
    }
}
