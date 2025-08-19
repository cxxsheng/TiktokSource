package com.ss.android.ugc.nimbleworker.scheduler;

import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;

/* loaded from: classes21.dex */
public interface ScheduleInfo {
    Condition condition();

    int priorityOffset();

    ResourceType resourceType();

    ScheduleType scheduleType();

    boolean sessionStart();

    SessionStrategy sessionStrategy();
}
