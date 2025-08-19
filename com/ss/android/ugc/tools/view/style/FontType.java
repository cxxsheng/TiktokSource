package com.ss.android.ugc.tools.view.style;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class FontType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FontType[] $VALUES;
    public static final FontType BOLD;
    public static final FontType BOLD_ITALIC;
    public static final FontType ITALIC;
    public static final FontType LIGHT;
    public static final FontType LIGHT_ITALIC;
    public static final FontType MEDIUM;
    public static final FontType MEDIUM_ITALIC;
    public static final FontType REGULAR;
    public final String FONT_NAME;
    public final int VALUE;

    public static EnumEntries<FontType> getEntries() {
        return $ENTRIES;
    }

    public final String getFONT_NAME() {
        return this.FONT_NAME;
    }

    public final int getVALUE() {
        return this.VALUE;
    }

    public static FontType[] values() {
        return (FontType[]) $VALUES.clone();
    }

    static {
        FontType fontType = new FontType("REGULAR", 0, "regular", 1);
        REGULAR = fontType;
        FontType fontType2 = new FontType("BOLD", 1, "bold", 2);
        BOLD = fontType2;
        FontType fontType3 = new FontType("BOLD_ITALIC", 2, "boldItalic", 3);
        BOLD_ITALIC = fontType3;
        FontType fontType4 = new FontType("ITALIC", 3, "italic", 4);
        ITALIC = fontType4;
        FontType fontType5 = new FontType("LIGHT", 4, "light", 5);
        LIGHT = fontType5;
        FontType fontType6 = new FontType("LIGHT_ITALIC", 5, "lightItalic", 6);
        LIGHT_ITALIC = fontType6;
        FontType fontType7 = new FontType("MEDIUM", 6, "medium", 7);
        MEDIUM = fontType7;
        FontType fontType8 = new FontType("MEDIUM_ITALIC", 7, "mediumItalic", 8);
        MEDIUM_ITALIC = fontType8;
        FontType[] fontTypeArr = {fontType, fontType2, fontType3, fontType4, fontType5, fontType6, fontType7, fontType8};
        $VALUES = fontTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fontTypeArr);
    }

    public static FontType valueOf(String str) {
        return (FontType) Enum.valueOf(FontType.class, str);
    }

    public FontType(String str, int i, String str2, int i2) {
        this.FONT_NAME = str2;
        this.VALUE = i2;
    }
}
