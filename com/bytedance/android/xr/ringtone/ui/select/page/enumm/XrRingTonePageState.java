package com.bytedance.android.xr.ringtone.ui.select.page.enumm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrRingTonePageState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrRingTonePageState[] $VALUES;
    public static final XrRingTonePageState EMPTY;
    public static final XrRingTonePageState ERROR;
    public static final XrRingTonePageState IDLE;
    public static final XrRingTonePageState LOADING;
    public static final XrRingTonePageState NORMAL;

    public static EnumEntries<XrRingTonePageState> getEntries() {
        return $ENTRIES;
    }

    public static XrRingTonePageState[] values() {
        return (XrRingTonePageState[]) $VALUES.clone();
    }

    static {
        XrRingTonePageState xrRingTonePageState = new XrRingTonePageState("IDLE", 0);
        IDLE = xrRingTonePageState;
        XrRingTonePageState xrRingTonePageState2 = new XrRingTonePageState("EMPTY", 1);
        EMPTY = xrRingTonePageState2;
        XrRingTonePageState xrRingTonePageState3 = new XrRingTonePageState("NORMAL", 2);
        NORMAL = xrRingTonePageState3;
        XrRingTonePageState xrRingTonePageState4 = new XrRingTonePageState("LOADING", 3);
        LOADING = xrRingTonePageState4;
        XrRingTonePageState xrRingTonePageState5 = new XrRingTonePageState("ERROR", 4);
        ERROR = xrRingTonePageState5;
        XrRingTonePageState[] xrRingTonePageStateArr = {xrRingTonePageState, xrRingTonePageState2, xrRingTonePageState3, xrRingTonePageState4, xrRingTonePageState5};
        $VALUES = xrRingTonePageStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrRingTonePageStateArr);
    }

    public static XrRingTonePageState valueOf(String str) {
        return (XrRingTonePageState) Enum.valueOf(XrRingTonePageState.class, str);
    }

    public XrRingTonePageState(String str, int i) {
    }
}
