package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class StopRingReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StopRingReason[] $VALUES;
    public final int value;
    public static final StopRingReason NOT_USED = new StopRingReason("NOT_USED", 0, 0);
    public static final StopRingReason USER_LEAVE_ROOM = new StopRingReason("USER_LEAVE_ROOM", 1, 1);
    public static final StopRingReason USER_IN_ROOM = new StopRingReason("USER_IN_ROOM", 2, 2);

    public static final /* synthetic */ StopRingReason[] $values() {
        return new StopRingReason[]{NOT_USED, USER_LEAVE_ROOM, USER_IN_ROOM};
    }

    public static EnumEntries<StopRingReason> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static StopRingReason[] values() {
        return (StopRingReason[]) $VALUES.clone();
    }

    static {
        StopRingReason[] stopRingReasonArr$values = $values();
        $VALUES = stopRingReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stopRingReasonArr$values);
    }

    public static StopRingReason valueOf(String str) {
        return (StopRingReason) Enum.valueOf(StopRingReason.class, str);
    }

    public StopRingReason(String str, int i, int i2) {
        this.value = i2;
    }
}
