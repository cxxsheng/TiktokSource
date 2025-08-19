package com.ss.android.ugc.aweme.feed.model.nearby;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class UiStyleBgAB {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UiStyleBgAB[] $VALUES;
    public static final UiStyleBgAB AB_CARD_LYNX_WITHOUT_NATIVE;
    public static final UiStyleBgAB AB_CARD_LYNX_WITH_NATIVE;
    public static final UiStyleBgAB AB_CARD_STYLE_1;
    public static final UiStyleBgAB AB_CARD_STYLE_1_BTN;
    public static final UiStyleBgAB AB_CARD_STYLE_2;
    public static final UiStyleBgAB AB_CARD_STYLE_2_BTN;
    public static final UiStyleBgAB NORMAL;
    public final int value;

    public static EnumEntries<UiStyleBgAB> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UiStyleBgAB[] values() {
        return (UiStyleBgAB[]) $VALUES.clone();
    }

    static {
        UiStyleBgAB uiStyleBgAB = new UiStyleBgAB("NORMAL", 0, 0);
        NORMAL = uiStyleBgAB;
        UiStyleBgAB uiStyleBgAB2 = new UiStyleBgAB("AB_CARD_STYLE_1", 1, 1);
        AB_CARD_STYLE_1 = uiStyleBgAB2;
        UiStyleBgAB uiStyleBgAB3 = new UiStyleBgAB("AB_CARD_STYLE_2", 2, 2);
        AB_CARD_STYLE_2 = uiStyleBgAB3;
        UiStyleBgAB uiStyleBgAB4 = new UiStyleBgAB("AB_CARD_STYLE_1_BTN", 3, 3);
        AB_CARD_STYLE_1_BTN = uiStyleBgAB4;
        UiStyleBgAB uiStyleBgAB5 = new UiStyleBgAB("AB_CARD_STYLE_2_BTN", 4, 4);
        AB_CARD_STYLE_2_BTN = uiStyleBgAB5;
        UiStyleBgAB uiStyleBgAB6 = new UiStyleBgAB("AB_CARD_LYNX_WITH_NATIVE", 5, 5);
        AB_CARD_LYNX_WITH_NATIVE = uiStyleBgAB6;
        UiStyleBgAB uiStyleBgAB7 = new UiStyleBgAB("AB_CARD_LYNX_WITHOUT_NATIVE", 6, 6);
        AB_CARD_LYNX_WITHOUT_NATIVE = uiStyleBgAB7;
        UiStyleBgAB[] uiStyleBgABArr = {uiStyleBgAB, uiStyleBgAB2, uiStyleBgAB3, uiStyleBgAB4, uiStyleBgAB5, uiStyleBgAB6, uiStyleBgAB7};
        $VALUES = uiStyleBgABArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uiStyleBgABArr);
    }

    public static UiStyleBgAB valueOf(String str) {
        return (UiStyleBgAB) Enum.valueOf(UiStyleBgAB.class, str);
    }

    public UiStyleBgAB(String str, int i, int i2) {
        this.value = i2;
    }
}
