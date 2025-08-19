package com.ss.ugc.android.editor.base.theme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class IconPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconPosition[] $VALUES;
    public static final IconPosition LEFT_BOTTOM;
    public static final IconPosition LEFT_TOP;
    public static final IconPosition NONE;
    public static final IconPosition RIGHT_BOTTOM;
    public static final IconPosition RIGHT_TOP;
    public final int value;

    public static EnumEntries<IconPosition> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static IconPosition[] values() {
        return (IconPosition[]) $VALUES.clone();
    }

    static {
        IconPosition iconPosition = new IconPosition("NONE", 0, -1);
        NONE = iconPosition;
        IconPosition iconPosition2 = new IconPosition("LEFT_TOP", 1, 8388659);
        LEFT_TOP = iconPosition2;
        IconPosition iconPosition3 = new IconPosition("RIGHT_TOP", 2, 8388661);
        RIGHT_TOP = iconPosition3;
        IconPosition iconPosition4 = new IconPosition("LEFT_BOTTOM", 3, 8388691);
        LEFT_BOTTOM = iconPosition4;
        IconPosition iconPosition5 = new IconPosition("RIGHT_BOTTOM", 4, 8388693);
        RIGHT_BOTTOM = iconPosition5;
        IconPosition[] iconPositionArr = {iconPosition, iconPosition2, iconPosition3, iconPosition4, iconPosition5};
        $VALUES = iconPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconPositionArr);
    }

    public static IconPosition valueOf(String str) {
        return (IconPosition) Enum.valueOf(IconPosition.class, str);
    }

    public IconPosition(String str, int i, int i2) {
        this.value = i2;
    }
}
