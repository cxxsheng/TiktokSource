package com.bytedance.android.shopping.store.mall.follows;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class DisplayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisplayType[] $VALUES;
    public static final DisplayType CONTENT_CARD_BOTTOM_WITH_FILTER;
    public static final DisplayType CONTENT_CARD_LAST;
    public static final DisplayType FILTER_CARD_FIRST;
    public static final DisplayType NORMAL;
    public final int value;

    public static EnumEntries<DisplayType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DisplayType[] values() {
        return (DisplayType[]) $VALUES.clone();
    }

    static {
        DisplayType displayType = new DisplayType("NORMAL", 0, 0);
        NORMAL = displayType;
        DisplayType displayType2 = new DisplayType("FILTER_CARD_FIRST", 1, 1);
        FILTER_CARD_FIRST = displayType2;
        DisplayType displayType3 = new DisplayType("CONTENT_CARD_BOTTOM_WITH_FILTER", 2, 2);
        CONTENT_CARD_BOTTOM_WITH_FILTER = displayType3;
        DisplayType displayType4 = new DisplayType("CONTENT_CARD_LAST", 3, 3);
        CONTENT_CARD_LAST = displayType4;
        DisplayType[] displayTypeArr = {displayType, displayType2, displayType3, displayType4};
        $VALUES = displayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(displayTypeArr);
    }

    public static DisplayType valueOf(String str) {
        return (DisplayType) Enum.valueOf(DisplayType.class, str);
    }

    public DisplayType(String str, int i, int i2) {
        this.value = i2;
    }
}
