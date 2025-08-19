package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DynamicResolutionOptType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicResolutionOptType[] $VALUES;
    public static final DynamicResolutionOptType DOWNGRADE_TO_LOWEST;
    public static final DynamicResolutionOptType FIND_LOWER_COMPARE_WITH_REMOTE;
    public static final DynamicResolutionOptType INVALID;
    public static final DynamicResolutionOptType REVERSE;
    public final int optInt;

    public static EnumEntries<DynamicResolutionOptType> getEntries() {
        return $ENTRIES;
    }

    public final int getOptInt() {
        return this.optInt;
    }

    public static DynamicResolutionOptType[] values() {
        return (DynamicResolutionOptType[]) $VALUES.clone();
    }

    static {
        DynamicResolutionOptType dynamicResolutionOptType = new DynamicResolutionOptType("INVALID", 0, -1);
        INVALID = dynamicResolutionOptType;
        DynamicResolutionOptType dynamicResolutionOptType2 = new DynamicResolutionOptType("DOWNGRADE_TO_LOWEST", 1, 1);
        DOWNGRADE_TO_LOWEST = dynamicResolutionOptType2;
        DynamicResolutionOptType dynamicResolutionOptType3 = new DynamicResolutionOptType("REVERSE", 2, 2);
        REVERSE = dynamicResolutionOptType3;
        DynamicResolutionOptType dynamicResolutionOptType4 = new DynamicResolutionOptType("FIND_LOWER_COMPARE_WITH_REMOTE", 3, 3);
        FIND_LOWER_COMPARE_WITH_REMOTE = dynamicResolutionOptType4;
        DynamicResolutionOptType[] dynamicResolutionOptTypeArr = {dynamicResolutionOptType, dynamicResolutionOptType2, dynamicResolutionOptType3, dynamicResolutionOptType4};
        $VALUES = dynamicResolutionOptTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicResolutionOptTypeArr);
    }

    public static DynamicResolutionOptType valueOf(String str) {
        return (DynamicResolutionOptType) Enum.valueOf(DynamicResolutionOptType.class, str);
    }

    public DynamicResolutionOptType(String str, int i, int i2) {
        this.optInt = i2;
    }
}
