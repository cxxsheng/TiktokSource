package com.ss.android.ugc.aweme.container.common.lifecycle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class LeaveType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LeaveType[] $VALUES;
    public static final LeaveType CHANGE_CITY;

    public static EnumEntries<LeaveType> getEntries() {
        return $ENTRIES;
    }

    public static LeaveType[] values() {
        return (LeaveType[]) $VALUES.clone();
    }

    static {
        LeaveType leaveType = new LeaveType();
        CHANGE_CITY = leaveType;
        LeaveType[] leaveTypeArr = {leaveType};
        $VALUES = leaveTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(leaveTypeArr);
    }

    public static LeaveType valueOf(String str) {
        return (LeaveType) Enum.valueOf(LeaveType.class, str);
    }
}
