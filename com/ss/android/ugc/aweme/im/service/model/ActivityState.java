package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ActivityState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActivityState[] $VALUES;
    public static final ActivityState NORMAL;
    public static final ActivityState PERMANENT_EXITED;
    public static final ActivityState TEMP_EXITED;
    public static final ActivityState UNKNOWN;
    public final int value;

    public static EnumEntries<ActivityState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ActivityState[] values() {
        return (ActivityState[]) $VALUES.clone();
    }

    static {
        ActivityState activityState = new ActivityState("UNKNOWN", 0, 0);
        UNKNOWN = activityState;
        ActivityState activityState2 = new ActivityState("NORMAL", 1, 1);
        NORMAL = activityState2;
        ActivityState activityState3 = new ActivityState("TEMP_EXITED", 2, 2);
        TEMP_EXITED = activityState3;
        ActivityState activityState4 = new ActivityState("PERMANENT_EXITED", 3, 3);
        PERMANENT_EXITED = activityState4;
        ActivityState[] activityStateArr = {activityState, activityState2, activityState3, activityState4};
        $VALUES = activityStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activityStateArr);
    }

    public static ActivityState valueOf(String str) {
        return (ActivityState) Enum.valueOf(ActivityState.class, str);
    }

    public ActivityState(String str, int i, int i2) {
        this.value = i2;
    }
}
