package com.ss.android.ugc.aweme.publish.settingsmanager.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class DisplayPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisplayPosition[] $VALUES;
    public static final DisplayPosition ADVANCE_SETTINGS_PANEL;
    public static final DisplayPosition NONE;
    public static final DisplayPosition PUBLISH_EXTEND_AREA;
    public final String uniqueName;

    public static EnumEntries<DisplayPosition> getEntries() {
        return $ENTRIES;
    }

    public final String getUniqueName() {
        return this.uniqueName;
    }

    public static DisplayPosition[] values() {
        return (DisplayPosition[]) $VALUES.clone();
    }

    static {
        DisplayPosition displayPosition = new DisplayPosition("NONE", 0, "none");
        NONE = displayPosition;
        DisplayPosition displayPosition2 = new DisplayPosition("PUBLISH_EXTEND_AREA", 1, "publish_extend_area");
        PUBLISH_EXTEND_AREA = displayPosition2;
        DisplayPosition displayPosition3 = new DisplayPosition("ADVANCE_SETTINGS_PANEL", 2, "advance_settings_panel");
        ADVANCE_SETTINGS_PANEL = displayPosition3;
        DisplayPosition[] displayPositionArr = {displayPosition, displayPosition2, displayPosition3};
        $VALUES = displayPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(displayPositionArr);
    }

    public static DisplayPosition valueOf(String str) {
        return (DisplayPosition) Enum.valueOf(DisplayPosition.class, str);
    }

    public DisplayPosition(String str, int i, String str2) {
        this.uniqueName = str2;
    }
}
