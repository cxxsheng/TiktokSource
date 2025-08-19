package com.ss.android.ugc.aweme.shortvideo.edit.interfaces;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ActivityEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActivityEvent[] $VALUES;
    public static final ActivityEvent DISPATCH_TOUCH_EVENT;

    public static EnumEntries<ActivityEvent> getEntries() {
        return $ENTRIES;
    }

    public static ActivityEvent[] values() {
        return (ActivityEvent[]) $VALUES.clone();
    }

    static {
        ActivityEvent activityEvent = new ActivityEvent();
        DISPATCH_TOUCH_EVENT = activityEvent;
        ActivityEvent[] activityEventArr = {activityEvent};
        $VALUES = activityEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activityEventArr);
    }

    public static ActivityEvent valueOf(String str) {
        return (ActivityEvent) Enum.valueOf(ActivityEvent.class, str);
    }
}
