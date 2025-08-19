package com.ss.android.ugc.aweme.im.format.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ConstValue$LeaveReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConstValue$LeaveReason[] $VALUES;
    public static final ConstValue$LeaveReason CLOSE_BY_USER;
    public static final ConstValue$LeaveReason DEVICE_ERROR;
    public static final ConstValue$LeaveReason ENTER_ERROR;
    public static final ConstValue$LeaveReason INCONSISTANT_CHAT_MODE;
    public static final ConstValue$LeaveReason OUTSIDE_FORCE_EXIT;
    public static final ConstValue$LeaveReason OUTSIDE_FORCE_REPLACE;

    public static EnumEntries<ConstValue$LeaveReason> getEntries() {
        return $ENTRIES;
    }

    public static ConstValue$LeaveReason[] values() {
        return (ConstValue$LeaveReason[]) $VALUES.clone();
    }

    static {
        ConstValue$LeaveReason constValue$LeaveReason = new ConstValue$LeaveReason("CLOSE_BY_USER", 0);
        CLOSE_BY_USER = constValue$LeaveReason;
        ConstValue$LeaveReason constValue$LeaveReason2 = new ConstValue$LeaveReason("ENTER_ERROR", 1);
        ENTER_ERROR = constValue$LeaveReason2;
        ConstValue$LeaveReason constValue$LeaveReason3 = new ConstValue$LeaveReason("INCONSISTANT_CHAT_MODE", 2);
        INCONSISTANT_CHAT_MODE = constValue$LeaveReason3;
        ConstValue$LeaveReason constValue$LeaveReason4 = new ConstValue$LeaveReason("DEVICE_ERROR", 3);
        DEVICE_ERROR = constValue$LeaveReason4;
        ConstValue$LeaveReason constValue$LeaveReason5 = new ConstValue$LeaveReason("OUTSIDE_FORCE_EXIT", 4);
        OUTSIDE_FORCE_EXIT = constValue$LeaveReason5;
        ConstValue$LeaveReason constValue$LeaveReason6 = new ConstValue$LeaveReason("OUTSIDE_FORCE_REPLACE", 5);
        OUTSIDE_FORCE_REPLACE = constValue$LeaveReason6;
        ConstValue$LeaveReason[] constValue$LeaveReasonArr = {constValue$LeaveReason, constValue$LeaveReason2, constValue$LeaveReason3, constValue$LeaveReason4, constValue$LeaveReason5, constValue$LeaveReason6};
        $VALUES = constValue$LeaveReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(constValue$LeaveReasonArr);
    }

    public static ConstValue$LeaveReason valueOf(String str) {
        return (ConstValue$LeaveReason) Enum.valueOf(ConstValue$LeaveReason.class, str);
    }

    public ConstValue$LeaveReason(String str, int i) {
    }
}
