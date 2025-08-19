package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ActivityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActivityType[] $VALUES;
    public static final ActivityType IM_LOW_ACTIVITY;
    public static final ActivityType KET_USER_GROUP;
    public static final ActivityType NONE;
    public final int value;

    public static EnumEntries<ActivityType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ActivityType[] values() {
        return (ActivityType[]) $VALUES.clone();
    }

    static {
        ActivityType activityType = new ActivityType("NONE", 0, 0);
        NONE = activityType;
        ActivityType activityType2 = new ActivityType("IM_LOW_ACTIVITY", 1, 1);
        IM_LOW_ACTIVITY = activityType2;
        ActivityType activityType3 = new ActivityType("KET_USER_GROUP", 2, 2);
        KET_USER_GROUP = activityType3;
        ActivityType[] activityTypeArr = {activityType, activityType2, activityType3};
        $VALUES = activityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activityTypeArr);
    }

    public static ActivityType valueOf(String str) {
        return (ActivityType) Enum.valueOf(ActivityType.class, str);
    }

    public ActivityType(String str, int i, int i2) {
        this.value = i2;
    }
}
