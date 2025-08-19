package com.ss.android.ugc.aweme.closefriends.colorring;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class ColorRingChangeReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ColorRingChangeReason[] $VALUES;
    public static final ColorRingChangeReason BIND;
    public static final ColorRingChangeReason DELAY_INIT;
    public static final ColorRingChangeReason OBSERVABLE_CHANGE;

    public static EnumEntries<ColorRingChangeReason> getEntries() {
        return $ENTRIES;
    }

    public static ColorRingChangeReason[] values() {
        return (ColorRingChangeReason[]) $VALUES.clone();
    }

    static {
        ColorRingChangeReason colorRingChangeReason = new ColorRingChangeReason("BIND", 0);
        BIND = colorRingChangeReason;
        ColorRingChangeReason colorRingChangeReason2 = new ColorRingChangeReason("OBSERVABLE_CHANGE", 1);
        OBSERVABLE_CHANGE = colorRingChangeReason2;
        ColorRingChangeReason colorRingChangeReason3 = new ColorRingChangeReason("DELAY_INIT", 2);
        DELAY_INIT = colorRingChangeReason3;
        ColorRingChangeReason[] colorRingChangeReasonArr = {colorRingChangeReason, colorRingChangeReason2, colorRingChangeReason3};
        $VALUES = colorRingChangeReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(colorRingChangeReasonArr);
    }

    public static ColorRingChangeReason valueOf(String str) {
        return (ColorRingChangeReason) Enum.valueOf(ColorRingChangeReason.class, str);
    }

    public ColorRingChangeReason(String str, int i) {
    }
}
