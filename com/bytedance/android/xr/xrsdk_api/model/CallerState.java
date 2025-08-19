package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class CallerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CallerState[] $VALUES;
    public static final CallerState ACCEPTED;
    public static final CallerState CONNECTING;
    public static final CallerState LEAVE;
    public static final CallerState REJECTED;
    public static final CallerState WAIT_ACCEPT;
    public final int state;

    public static EnumEntries<CallerState> getEntries() {
        return $ENTRIES;
    }

    public final int getState() {
        return this.state;
    }

    public static CallerState[] values() {
        return (CallerState[]) $VALUES.clone();
    }

    static {
        CallerState callerState = new CallerState("WAIT_ACCEPT", 0, 0);
        WAIT_ACCEPT = callerState;
        CallerState callerState2 = new CallerState("CONNECTING", 1, 1);
        CONNECTING = callerState2;
        CallerState callerState3 = new CallerState("ACCEPTED", 2, 2);
        ACCEPTED = callerState3;
        CallerState callerState4 = new CallerState("REJECTED", 3, 3);
        REJECTED = callerState4;
        CallerState callerState5 = new CallerState("LEAVE", 4, 4);
        LEAVE = callerState5;
        CallerState[] callerStateArr = {callerState, callerState2, callerState3, callerState4, callerState5};
        $VALUES = callerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(callerStateArr);
    }

    public static CallerState valueOf(String str) {
        return (CallerState) Enum.valueOf(CallerState.class, str);
    }

    public CallerState(String str, int i, int i2) {
        this.state = i2;
    }
}
