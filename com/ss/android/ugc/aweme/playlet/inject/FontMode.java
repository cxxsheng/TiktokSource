package com.ss.android.ugc.aweme.playlet.inject;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FontMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FontMode[] $VALUES;
    public static final FontMode SCALE_100;
    public static final FontMode SCALE_115;
    public static final FontMode SCALE_130;
    public final float value;

    public static EnumEntries<FontMode> getEntries() {
        return $ENTRIES;
    }

    public final float getValue() {
        return this.value;
    }

    public static FontMode[] values() {
        return (FontMode[]) $VALUES.clone();
    }

    static {
        FontMode fontMode = new FontMode("SCALE_100", 0, 1.0f);
        SCALE_100 = fontMode;
        FontMode fontMode2 = new FontMode("SCALE_115", 1, 1.15f);
        SCALE_115 = fontMode2;
        FontMode fontMode3 = new FontMode("SCALE_130", 2, 1.3f);
        SCALE_130 = fontMode3;
        FontMode[] fontModeArr = {fontMode, fontMode2, fontMode3};
        $VALUES = fontModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fontModeArr);
    }

    public static FontMode valueOf(String str) {
        return (FontMode) Enum.valueOf(FontMode.class, str);
    }

    public FontMode(String str, int i, float f) {
        this.value = f;
    }
}
