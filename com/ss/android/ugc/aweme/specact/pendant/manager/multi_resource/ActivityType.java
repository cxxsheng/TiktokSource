package com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class ActivityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActivityType[] $VALUES;
    public static final ActivityType NORMAL;
    public static final ActivityType TIME_LIMITED;
    public final int type;

    public static EnumEntries<ActivityType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ActivityType[] values() {
        return (ActivityType[]) $VALUES.clone();
    }

    static {
        ActivityType activityType = new ActivityType("NORMAL", 0, 0);
        NORMAL = activityType;
        ActivityType activityType2 = new ActivityType("TIME_LIMITED", 1, 1);
        TIME_LIMITED = activityType2;
        ActivityType[] activityTypeArr = {activityType, activityType2};
        $VALUES = activityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activityTypeArr);
    }

    public static ActivityType valueOf(String str) {
        return (ActivityType) Enum.valueOf(ActivityType.class, str);
    }

    public ActivityType(String str, int i, int i2) {
        this.type = i2;
    }
}
