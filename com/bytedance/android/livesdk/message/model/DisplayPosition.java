package com.bytedance.android.livesdk.message.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class DisplayPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisplayPosition[] $VALUES;
    public static final DisplayPosition ComboTray;
    public static final DisplayPosition GiftPanelTopBar;
    public static final DisplayPosition UnusedPosition;
    public final int value;

    public static EnumEntries<DisplayPosition> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DisplayPosition[] values() {
        return (DisplayPosition[]) $VALUES.clone();
    }

    static {
        DisplayPosition displayPosition = new DisplayPosition("UnusedPosition", 0, 0);
        UnusedPosition = displayPosition;
        DisplayPosition displayPosition2 = new DisplayPosition("GiftPanelTopBar", 1, 1);
        GiftPanelTopBar = displayPosition2;
        DisplayPosition displayPosition3 = new DisplayPosition("ComboTray", 2, 2);
        ComboTray = displayPosition3;
        DisplayPosition[] displayPositionArr = {displayPosition, displayPosition2, displayPosition3};
        $VALUES = displayPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(displayPositionArr);
    }

    public static DisplayPosition valueOf(String str) {
        return (DisplayPosition) Enum.valueOf(DisplayPosition.class, str);
    }

    public DisplayPosition(String str, int i, int i2) {
        this.value = i2;
    }
}
