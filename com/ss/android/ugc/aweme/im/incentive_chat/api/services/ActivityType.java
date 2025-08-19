package com.ss.android.ugc.aweme.im.incentive_chat.api.services;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ActivityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActivityType[] $VALUES;
    public static final ActivityType Both;
    public static final ActivityType Group;
    public static final ActivityType Private;

    public static EnumEntries<ActivityType> getEntries() {
        return $ENTRIES;
    }

    public static ActivityType[] values() {
        return (ActivityType[]) $VALUES.clone();
    }

    public final boolean hasGroup() {
        if (this != Group && this != Both) {
            return false;
        }
        return true;
    }

    public final boolean hasPrivate() {
        if (this != Private && this != Both) {
            return false;
        }
        return true;
    }

    static {
        ActivityType activityType = new ActivityType("Private", 0);
        Private = activityType;
        ActivityType activityType2 = new ActivityType("Group", 1);
        Group = activityType2;
        ActivityType activityType3 = new ActivityType("Both", 2);
        Both = activityType3;
        ActivityType[] activityTypeArr = {activityType, activityType2, activityType3};
        $VALUES = activityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activityTypeArr);
    }

    public static ActivityType valueOf(String str) {
        return (ActivityType) Enum.valueOf(ActivityType.class, str);
    }

    public ActivityType(String str, int i) {
    }
}
