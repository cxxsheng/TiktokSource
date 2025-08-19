package com.ss.android.ugc.nimbleworker.scheduler.session;

import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;

/* loaded from: classes21.dex */
public interface SessionStrategy {
    boolean enable(long j);

    long id();

    ResourceType resourceType(long j);

    ScheduleType scheduleType(long j);

    SessionStrategyType type();
}
