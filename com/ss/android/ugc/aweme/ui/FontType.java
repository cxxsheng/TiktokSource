package com.ss.android.ugc.aweme.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class FontType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FontType[] $VALUES;
    public static final FontType DOUYIN_NUMBER_EXTRA_BOLD;
    public static final FontType DOUYIN_NUMBER_EXTRA_MEDIUM;
    public static final FontType DOUYIN_PING_FANG;
    public final String fontName;

    public static EnumEntries<FontType> getEntries() {
        return $ENTRIES;
    }

    public final String getFontName() {
        return this.fontName;
    }

    public static FontType[] values() {
        return (FontType[]) $VALUES.clone();
    }

    static {
        FontType fontType = new FontType("DOUYIN_NUMBER_EXTRA_BOLD", 0, "douyin_number_extra_bold");
        DOUYIN_NUMBER_EXTRA_BOLD = fontType;
        FontType fontType2 = new FontType("DOUYIN_NUMBER_EXTRA_MEDIUM", 1, "douyin_number_medium");
        DOUYIN_NUMBER_EXTRA_MEDIUM = fontType2;
        FontType fontType3 = new FontType("DOUYIN_PING_FANG", 2, "PingFang SC");
        DOUYIN_PING_FANG = fontType3;
        FontType[] fontTypeArr = {fontType, fontType2, fontType3};
        $VALUES = fontTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fontTypeArr);
    }

    public static FontType valueOf(String str) {
        return (FontType) Enum.valueOf(FontType.class, str);
    }

    public FontType(String str, int i, String str2) {
        this.fontName = str2;
    }
}
