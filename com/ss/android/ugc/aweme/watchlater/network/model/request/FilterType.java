package com.ss.android.ugc.aweme.watchlater.network.model.request;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class FilterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterType[] $VALUES;
    public static final FilterType ITEM_DURATION;
    public static final FilterType ITEM_FINISH;
    public static final FilterType ITEM_UN_FINISH;
    public final int value;

    public static EnumEntries<FilterType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FilterType[] values() {
        return (FilterType[]) $VALUES.clone();
    }

    static {
        FilterType filterType = new FilterType("ITEM_DURATION", 0, 1);
        ITEM_DURATION = filterType;
        FilterType filterType2 = new FilterType("ITEM_UN_FINISH", 1, 2);
        ITEM_UN_FINISH = filterType2;
        FilterType filterType3 = new FilterType("ITEM_FINISH", 2, 3);
        ITEM_FINISH = filterType3;
        FilterType[] filterTypeArr = {filterType, filterType2, filterType3};
        $VALUES = filterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterTypeArr);
    }

    public static FilterType valueOf(String str) {
        return (FilterType) Enum.valueOf(FilterType.class, str);
    }

    public FilterType(String str, int i, int i2) {
        this.value = i2;
    }
}
