package com.bytedance.android.xr.interaction.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class OpSendState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpSendState[] $VALUES;
    public static final OpSendState CANCEL;
    public static final OpSendState FAIL;
    public static final OpSendState PREPARE;
    public static final OpSendState SENDING;
    public static final OpSendState SENT;
    public static final OpSendState TIMEOUT;
    public final String STATE;

    public static EnumEntries<OpSendState> getEntries() {
        return $ENTRIES;
    }

    public final String getSTATE() {
        return this.STATE;
    }

    public static OpSendState[] values() {
        return (OpSendState[]) $VALUES.clone();
    }

    static {
        OpSendState opSendState = new OpSendState("PREPARE", 0, "prepare");
        PREPARE = opSendState;
        OpSendState opSendState2 = new OpSendState("SENDING", 1, "sending");
        SENDING = opSendState2;
        OpSendState opSendState3 = new OpSendState("SENT", 2, "sent");
        SENT = opSendState3;
        OpSendState opSendState4 = new OpSendState("CANCEL", 3, "cancel");
        CANCEL = opSendState4;
        OpSendState opSendState5 = new OpSendState("TIMEOUT", 4, "timeout");
        TIMEOUT = opSendState5;
        OpSendState opSendState6 = new OpSendState("FAIL", 5, "fail");
        FAIL = opSendState6;
        OpSendState[] opSendStateArr = {opSendState, opSendState2, opSendState3, opSendState4, opSendState5, opSendState6};
        $VALUES = opSendStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(opSendStateArr);
    }

    public static OpSendState valueOf(String str) {
        return (OpSendState) Enum.valueOf(OpSendState.class, str);
    }

    public OpSendState(String str, int i, String str2) {
        this.STATE = str2;
    }
}
