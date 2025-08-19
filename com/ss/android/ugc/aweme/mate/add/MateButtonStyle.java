package com.ss.android.ugc.aweme.mate.add;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class MateButtonStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MateButtonStyle[] $VALUES;
    public static final MateButtonStyle STYLE_FRESH;
    public static final MateButtonStyle STYLE_GRAY;
    public static final MateButtonStyle STYLE_PURPLE;
    public static final MateButtonStyle STYLE_ROUND;
    public static final MateButtonStyle STYLE_STRONG;
    public final int value;

    public static EnumEntries<MateButtonStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MateButtonStyle[] values() {
        return (MateButtonStyle[]) $VALUES.clone();
    }

    static {
        MateButtonStyle mateButtonStyle = new MateButtonStyle("STYLE_STRONG", 0, 0);
        STYLE_STRONG = mateButtonStyle;
        MateButtonStyle mateButtonStyle2 = new MateButtonStyle("STYLE_FRESH", 1, 1);
        STYLE_FRESH = mateButtonStyle2;
        MateButtonStyle mateButtonStyle3 = new MateButtonStyle("STYLE_GRAY", 2, 2);
        STYLE_GRAY = mateButtonStyle3;
        MateButtonStyle mateButtonStyle4 = new MateButtonStyle("STYLE_PURPLE", 3, 3);
        STYLE_PURPLE = mateButtonStyle4;
        MateButtonStyle mateButtonStyle5 = new MateButtonStyle("STYLE_ROUND", 4, 4);
        STYLE_ROUND = mateButtonStyle5;
        MateButtonStyle[] mateButtonStyleArr = {mateButtonStyle, mateButtonStyle2, mateButtonStyle3, mateButtonStyle4, mateButtonStyle5};
        $VALUES = mateButtonStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mateButtonStyleArr);
    }

    public static MateButtonStyle valueOf(String str) {
        return (MateButtonStyle) Enum.valueOf(MateButtonStyle.class, str);
    }

    public MateButtonStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
