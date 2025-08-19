package com.ss.android.ugc.aweme.poi.mall.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class SelectorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectorType[] $VALUES;
    public static final SelectorType CATEGORY;
    public static final SelectorType FLOOR;
    public static final SelectorType NONE;
    public static final SelectorType SORT;
    public final int value;

    public static EnumEntries<SelectorType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SelectorType[] values() {
        return (SelectorType[]) $VALUES.clone();
    }

    static {
        SelectorType selectorType = new SelectorType("NONE", 0, -1);
        NONE = selectorType;
        SelectorType selectorType2 = new SelectorType("FLOOR", 1, 0);
        FLOOR = selectorType2;
        SelectorType selectorType3 = new SelectorType("CATEGORY", 2, 1);
        CATEGORY = selectorType3;
        SelectorType selectorType4 = new SelectorType("SORT", 3, 2);
        SORT = selectorType4;
        SelectorType[] selectorTypeArr = {selectorType, selectorType2, selectorType3, selectorType4};
        $VALUES = selectorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectorTypeArr);
    }

    public static SelectorType valueOf(String str) {
        return (SelectorType) Enum.valueOf(SelectorType.class, str);
    }

    public SelectorType(String str, int i, int i2) {
        this.value = i2;
    }
}
