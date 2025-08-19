package com.bytedance.android.xr.interaction.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XRStickerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XRStickerState[] $VALUES;
    public static final XRStickerState CHECKED;
    public static final XRStickerState LOADING;
    public static final XRStickerState UN_CHECKED;
    public int value;

    public static EnumEntries<XRStickerState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XRStickerState[] values() {
        return (XRStickerState[]) $VALUES.clone();
    }

    static {
        XRStickerState xRStickerState = new XRStickerState("UN_CHECKED", 0, 0);
        UN_CHECKED = xRStickerState;
        XRStickerState xRStickerState2 = new XRStickerState("LOADING", 1, 1);
        LOADING = xRStickerState2;
        XRStickerState xRStickerState3 = new XRStickerState("CHECKED", 2, 2);
        CHECKED = xRStickerState3;
        XRStickerState[] xRStickerStateArr = {xRStickerState, xRStickerState2, xRStickerState3};
        $VALUES = xRStickerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xRStickerStateArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static XRStickerState valueOf(String str) {
        return (XRStickerState) Enum.valueOf(XRStickerState.class, str);
    }

    public XRStickerState(String str, int i, int i2) {
        this.value = i2;
    }
}
