package com.ss.android.ugc.aweme.homepage.edit.model;

import X.C2210951BYk;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PinTopStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PinTopStyle[] $VALUES;
    public static final PinTopStyle BOTTOM_WINDOW;
    public static final PinTopStyle BUSINESS;
    public static final PinTopStyle COMPLEX_SNACK_BAR;
    public static final C2210951BYk Companion;
    public static final PinTopStyle MID_WINDOW;
    public static final PinTopStyle NORMAL_SNACK_BAR;
    public final String strValue;

    public static EnumEntries<PinTopStyle> getEntries() {
        return $ENTRIES;
    }

    public final String getStrValue() {
        return this.strValue;
    }

    public static PinTopStyle[] values() {
        return (PinTopStyle[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1BYk] */
    static {
        PinTopStyle pinTopStyle = new PinTopStyle("BUSINESS", 0, "business");
        BUSINESS = pinTopStyle;
        PinTopStyle pinTopStyle2 = new PinTopStyle("NORMAL_SNACK_BAR", 1, "pin_top_snack_bar");
        NORMAL_SNACK_BAR = pinTopStyle2;
        PinTopStyle pinTopStyle3 = new PinTopStyle("COMPLEX_SNACK_BAR", 2, "pin_top_complex_snackbar");
        COMPLEX_SNACK_BAR = pinTopStyle3;
        PinTopStyle pinTopStyle4 = new PinTopStyle("MID_WINDOW", 3, "pin_top_mid_window");
        MID_WINDOW = pinTopStyle4;
        PinTopStyle pinTopStyle5 = new PinTopStyle("BOTTOM_WINDOW", 4, "pin_top_bottom_window");
        BOTTOM_WINDOW = pinTopStyle5;
        PinTopStyle[] pinTopStyleArr = {pinTopStyle, pinTopStyle2, pinTopStyle3, pinTopStyle4, pinTopStyle5};
        $VALUES = pinTopStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pinTopStyleArr);
        Companion = new Object() { // from class: X.1BYk
        };
    }

    public static PinTopStyle valueOf(String str) {
        return (PinTopStyle) Enum.valueOf(PinTopStyle.class, str);
    }

    public PinTopStyle(String str, int i, String str2) {
        this.strValue = str2;
    }
}
