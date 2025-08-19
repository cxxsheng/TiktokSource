package com.bytedance.android.shopping.orderlist.common.widgets.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class BarTheme {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BarTheme[] $VALUES;
    public static final BarTheme DARK;
    public static final BarTheme LIGHT;
    public final String value;

    public static EnumEntries<BarTheme> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static BarTheme[] values() {
        return (BarTheme[]) $VALUES.clone();
    }

    static {
        BarTheme barTheme = new BarTheme("DARK", 0, "dark");
        DARK = barTheme;
        BarTheme barTheme2 = new BarTheme("LIGHT", 1, "light");
        LIGHT = barTheme2;
        BarTheme[] barThemeArr = {barTheme, barTheme2};
        $VALUES = barThemeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(barThemeArr);
    }

    public static BarTheme valueOf(String str) {
        return (BarTheme) Enum.valueOf(BarTheme.class, str);
    }

    public BarTheme(String str, int i, String str2) {
        this.value = str2;
    }
}
