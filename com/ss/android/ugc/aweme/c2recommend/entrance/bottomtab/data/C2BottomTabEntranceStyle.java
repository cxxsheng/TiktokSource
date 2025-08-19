package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class C2BottomTabEntranceStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2BottomTabEntranceStyle[] $VALUES;
    public static final C2BottomTabEntranceStyle DOUBLE_CARD;
    public static final C2BottomTabEntranceStyle DOUBLE_CARD_TEXT;
    public static final C2BottomTabEntranceStyle ICON;
    public static final C2BottomTabEntranceStyle ICON_TEXT;
    public final String configStyle;

    public static EnumEntries<C2BottomTabEntranceStyle> getEntries() {
        return $ENTRIES;
    }

    public final String getConfigStyle() {
        return this.configStyle;
    }

    public static C2BottomTabEntranceStyle[] values() {
        return (C2BottomTabEntranceStyle[]) $VALUES.clone();
    }

    static {
        C2BottomTabEntranceStyle c2BottomTabEntranceStyle = new C2BottomTabEntranceStyle("DOUBLE_CARD", 0, "double_card");
        DOUBLE_CARD = c2BottomTabEntranceStyle;
        C2BottomTabEntranceStyle c2BottomTabEntranceStyle2 = new C2BottomTabEntranceStyle("DOUBLE_CARD_TEXT", 1, "double_card_text");
        DOUBLE_CARD_TEXT = c2BottomTabEntranceStyle2;
        C2BottomTabEntranceStyle c2BottomTabEntranceStyle3 = new C2BottomTabEntranceStyle("ICON_TEXT", 2, "icon_text");
        ICON_TEXT = c2BottomTabEntranceStyle3;
        C2BottomTabEntranceStyle c2BottomTabEntranceStyle4 = new C2BottomTabEntranceStyle("ICON", 3, "icon");
        ICON = c2BottomTabEntranceStyle4;
        C2BottomTabEntranceStyle[] c2BottomTabEntranceStyleArr = {c2BottomTabEntranceStyle, c2BottomTabEntranceStyle2, c2BottomTabEntranceStyle3, c2BottomTabEntranceStyle4};
        $VALUES = c2BottomTabEntranceStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2BottomTabEntranceStyleArr);
    }

    public static C2BottomTabEntranceStyle valueOf(String str) {
        return (C2BottomTabEntranceStyle) Enum.valueOf(C2BottomTabEntranceStyle.class, str);
    }

    public C2BottomTabEntranceStyle(String str, int i, String str2) {
        this.configStyle = str2;
    }
}
