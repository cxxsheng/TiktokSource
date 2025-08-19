package com.ss.android.ugc.tools.view.anim;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class Padding {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Padding[] $VALUES;
    public static final Padding BOTTOM;
    public static final Padding LEFT;
    public static final Padding RIGHT;
    public static final Padding TOP;

    public static EnumEntries<Padding> getEntries() {
        return $ENTRIES;
    }

    public static Padding[] values() {
        return (Padding[]) $VALUES.clone();
    }

    static {
        Padding padding = new Padding("LEFT", 0);
        LEFT = padding;
        Padding padding2 = new Padding("TOP", 1);
        TOP = padding2;
        Padding padding3 = new Padding("RIGHT", 2);
        RIGHT = padding3;
        Padding padding4 = new Padding("BOTTOM", 3);
        BOTTOM = padding4;
        Padding[] paddingArr = {padding, padding2, padding3, padding4};
        $VALUES = paddingArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paddingArr);
    }

    public static Padding valueOf(String str) {
        return (Padding) Enum.valueOf(Padding.class, str);
    }

    public Padding(String str, int i) {
    }
}
