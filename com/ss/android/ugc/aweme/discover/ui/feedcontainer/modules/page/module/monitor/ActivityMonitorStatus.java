package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class ActivityMonitorStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActivityMonitorStatus[] $VALUES;
    public static final ActivityMonitorStatus ACTIVITY_BACKGROUND;
    public static final ActivityMonitorStatus APP_BACKGROUND;
    public static final ActivityMonitorStatus FOREGROUND;
    public static final ActivityMonitorStatus PAUSED;
    public static final ActivityMonitorStatus UNKNOWN;

    public static EnumEntries<ActivityMonitorStatus> getEntries() {
        return $ENTRIES;
    }

    public static ActivityMonitorStatus[] values() {
        return (ActivityMonitorStatus[]) $VALUES.clone();
    }

    static {
        ActivityMonitorStatus activityMonitorStatus = new ActivityMonitorStatus("UNKNOWN", 0);
        UNKNOWN = activityMonitorStatus;
        ActivityMonitorStatus activityMonitorStatus2 = new ActivityMonitorStatus("APP_BACKGROUND", 1);
        APP_BACKGROUND = activityMonitorStatus2;
        ActivityMonitorStatus activityMonitorStatus3 = new ActivityMonitorStatus("ACTIVITY_BACKGROUND", 2);
        ACTIVITY_BACKGROUND = activityMonitorStatus3;
        ActivityMonitorStatus activityMonitorStatus4 = new ActivityMonitorStatus("FOREGROUND", 3);
        FOREGROUND = activityMonitorStatus4;
        ActivityMonitorStatus activityMonitorStatus5 = new ActivityMonitorStatus("PAUSED", 4);
        PAUSED = activityMonitorStatus5;
        ActivityMonitorStatus[] activityMonitorStatusArr = {activityMonitorStatus, activityMonitorStatus2, activityMonitorStatus3, activityMonitorStatus4, activityMonitorStatus5};
        $VALUES = activityMonitorStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activityMonitorStatusArr);
    }

    public static ActivityMonitorStatus valueOf(String str) {
        return (ActivityMonitorStatus) Enum.valueOf(ActivityMonitorStatus.class, str);
    }

    public ActivityMonitorStatus(String str, int i) {
    }
}
