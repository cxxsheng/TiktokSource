package com.bytedance.dux.compose.basic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class DuxThemeColorMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DuxThemeColorMode[] $VALUES;
    public static final DuxThemeColorMode DARK;
    public static final DuxThemeColorMode LIGHT;
    public final int themeColorMode;

    public static EnumEntries<DuxThemeColorMode> getEntries() {
        return $ENTRIES;
    }

    public final int getThemeColorMode() {
        return this.themeColorMode;
    }

    public static DuxThemeColorMode[] values() {
        return (DuxThemeColorMode[]) $VALUES.clone();
    }

    static {
        DuxThemeColorMode duxThemeColorMode = new DuxThemeColorMode("DARK", 0, 0);
        DARK = duxThemeColorMode;
        DuxThemeColorMode duxThemeColorMode2 = new DuxThemeColorMode("LIGHT", 1, 1);
        LIGHT = duxThemeColorMode2;
        DuxThemeColorMode[] duxThemeColorModeArr = {duxThemeColorMode, duxThemeColorMode2};
        $VALUES = duxThemeColorModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(duxThemeColorModeArr);
    }

    public static DuxThemeColorMode valueOf(String str) {
        return (DuxThemeColorMode) Enum.valueOf(DuxThemeColorMode.class, str);
    }

    public DuxThemeColorMode(String str, int i, int i2) {
        this.themeColorMode = i2;
    }
}
