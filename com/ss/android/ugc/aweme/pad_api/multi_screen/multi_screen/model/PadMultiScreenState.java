package com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PadMultiScreenState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadMultiScreenState[] $VALUES;
    public static final PadMultiScreenState PAD_MULTI_STATE_CLOSED;
    public static final PadMultiScreenState PAD_MULTI_STATE_CLOSING;
    public static final PadMultiScreenState PAD_MULTI_STATE_OPENED;
    public static final PadMultiScreenState PAD_MULTI_STATE_OPENING;

    public static EnumEntries<PadMultiScreenState> getEntries() {
        return $ENTRIES;
    }

    public static PadMultiScreenState[] values() {
        return (PadMultiScreenState[]) $VALUES.clone();
    }

    static {
        PadMultiScreenState padMultiScreenState = new PadMultiScreenState("PAD_MULTI_STATE_CLOSED", 0);
        PAD_MULTI_STATE_CLOSED = padMultiScreenState;
        PadMultiScreenState padMultiScreenState2 = new PadMultiScreenState("PAD_MULTI_STATE_CLOSING", 1);
        PAD_MULTI_STATE_CLOSING = padMultiScreenState2;
        PadMultiScreenState padMultiScreenState3 = new PadMultiScreenState("PAD_MULTI_STATE_OPENING", 2);
        PAD_MULTI_STATE_OPENING = padMultiScreenState3;
        PadMultiScreenState padMultiScreenState4 = new PadMultiScreenState("PAD_MULTI_STATE_OPENED", 3);
        PAD_MULTI_STATE_OPENED = padMultiScreenState4;
        PadMultiScreenState[] padMultiScreenStateArr = {padMultiScreenState, padMultiScreenState2, padMultiScreenState3, padMultiScreenState4};
        $VALUES = padMultiScreenStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padMultiScreenStateArr);
    }

    public static PadMultiScreenState valueOf(String str) {
        return (PadMultiScreenState) Enum.valueOf(PadMultiScreenState.class, str);
    }

    public PadMultiScreenState(String str, int i) {
    }
}
