package com.bytedance.android.livesdk.livecommerce.iron.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class FontFamilyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FontFamilyType[] $VALUES;
    public static final FontFamilyType DOUYIN_NUMBER_ABC;
    public static final FontFamilyType DOUYIN_SANS;
    public final int type;

    public static EnumEntries<FontFamilyType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static FontFamilyType[] values() {
        return (FontFamilyType[]) $VALUES.clone();
    }

    static {
        FontFamilyType fontFamilyType = new FontFamilyType("DOUYIN_SANS", 0, 1);
        DOUYIN_SANS = fontFamilyType;
        FontFamilyType fontFamilyType2 = new FontFamilyType("DOUYIN_NUMBER_ABC", 1, 2);
        DOUYIN_NUMBER_ABC = fontFamilyType2;
        FontFamilyType[] fontFamilyTypeArr = {fontFamilyType, fontFamilyType2};
        $VALUES = fontFamilyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fontFamilyTypeArr);
    }

    public static FontFamilyType valueOf(String str) {
        return (FontFamilyType) Enum.valueOf(FontFamilyType.class, str);
    }

    public FontFamilyType(String str, int i, int i2) {
        this.type = i2;
    }
}
