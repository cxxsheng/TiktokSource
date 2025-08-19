package com.ss.android.ugc.aweme.tools.external.recentdelete.network;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class RecentDeleteActionFailType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecentDeleteActionFailType[] $VALUES;
    public static final RecentDeleteActionFailType DISABLE_SOFT_RECOVERY;
    public static final RecentDeleteActionFailType FULLY_FAIL;
    public static final RecentDeleteActionFailType PARTLY_FAIL;
    public static final RecentDeleteActionFailType SUCCESS;
    public final int value;

    public static EnumEntries<RecentDeleteActionFailType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RecentDeleteActionFailType[] values() {
        return (RecentDeleteActionFailType[]) $VALUES.clone();
    }

    static {
        RecentDeleteActionFailType recentDeleteActionFailType = new RecentDeleteActionFailType("SUCCESS", 0, 0);
        SUCCESS = recentDeleteActionFailType;
        RecentDeleteActionFailType recentDeleteActionFailType2 = new RecentDeleteActionFailType("PARTLY_FAIL", 1, 1);
        PARTLY_FAIL = recentDeleteActionFailType2;
        RecentDeleteActionFailType recentDeleteActionFailType3 = new RecentDeleteActionFailType("FULLY_FAIL", 2, 2);
        FULLY_FAIL = recentDeleteActionFailType3;
        RecentDeleteActionFailType recentDeleteActionFailType4 = new RecentDeleteActionFailType("DISABLE_SOFT_RECOVERY", 3, 3);
        DISABLE_SOFT_RECOVERY = recentDeleteActionFailType4;
        RecentDeleteActionFailType[] recentDeleteActionFailTypeArr = {recentDeleteActionFailType, recentDeleteActionFailType2, recentDeleteActionFailType3, recentDeleteActionFailType4};
        $VALUES = recentDeleteActionFailTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recentDeleteActionFailTypeArr);
    }

    public static RecentDeleteActionFailType valueOf(String str) {
        return (RecentDeleteActionFailType) Enum.valueOf(RecentDeleteActionFailType.class, str);
    }

    public RecentDeleteActionFailType(String str, int i, int i2) {
        this.value = i2;
    }
}
