package com.ss.android.ugc.aweme.tools.external.recentdelete.network;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class RecentDeleteActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecentDeleteActionType[] $VALUES;
    public static final RecentDeleteActionType DELETE;
    public static final RecentDeleteActionType INVALID;
    public static final RecentDeleteActionType RESTORE;
    public final int value;

    public static EnumEntries<RecentDeleteActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RecentDeleteActionType[] values() {
        return (RecentDeleteActionType[]) $VALUES.clone();
    }

    static {
        RecentDeleteActionType recentDeleteActionType = new RecentDeleteActionType("INVALID", 0, 0);
        INVALID = recentDeleteActionType;
        RecentDeleteActionType recentDeleteActionType2 = new RecentDeleteActionType("DELETE", 1, 1);
        DELETE = recentDeleteActionType2;
        RecentDeleteActionType recentDeleteActionType3 = new RecentDeleteActionType("RESTORE", 2, 2);
        RESTORE = recentDeleteActionType3;
        RecentDeleteActionType[] recentDeleteActionTypeArr = {recentDeleteActionType, recentDeleteActionType2, recentDeleteActionType3};
        $VALUES = recentDeleteActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recentDeleteActionTypeArr);
    }

    public static RecentDeleteActionType valueOf(String str) {
        return (RecentDeleteActionType) Enum.valueOf(RecentDeleteActionType.class, str);
    }

    public RecentDeleteActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
