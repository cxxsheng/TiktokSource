package com.ss.android.ugc.aweme.feed.newfollow.p023const;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class ColorMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ColorMode[] $VALUES;
    public static final ColorMode MODE_DARK;
    public static final ColorMode MODE_LIGHT;
    public static final ColorMode MODE_LIGHT_OR_DARK;

    public static EnumEntries<ColorMode> getEntries() {
        return $ENTRIES;
    }

    public static ColorMode[] values() {
        return (ColorMode[]) $VALUES.clone();
    }

    static {
        ColorMode colorMode = new ColorMode("MODE_LIGHT", 0);
        MODE_LIGHT = colorMode;
        ColorMode colorMode2 = new ColorMode("MODE_DARK", 1);
        MODE_DARK = colorMode2;
        ColorMode colorMode3 = new ColorMode("MODE_LIGHT_OR_DARK", 2);
        MODE_LIGHT_OR_DARK = colorMode3;
        ColorMode[] colorModeArr = {colorMode, colorMode2, colorMode3};
        $VALUES = colorModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(colorModeArr);
    }

    public static ColorMode valueOf(String str) {
        return (ColorMode) Enum.valueOf(ColorMode.class, str);
    }

    public ColorMode(String str, int i) {
    }
}
