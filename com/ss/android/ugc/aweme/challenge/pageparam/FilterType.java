package com.ss.android.ugc.aweme.challenge.pageparam;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FilterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterType[] $VALUES;
    public static final FilterType TYPE_NORMAL;
    public static final FilterType TYPE_NO_FILTER;

    public static EnumEntries<FilterType> getEntries() {
        return $ENTRIES;
    }

    public static FilterType[] values() {
        return (FilterType[]) $VALUES.clone();
    }

    static {
        FilterType filterType = new FilterType("TYPE_NO_FILTER", 0);
        TYPE_NO_FILTER = filterType;
        FilterType filterType2 = new FilterType("TYPE_NORMAL", 1);
        TYPE_NORMAL = filterType2;
        FilterType[] filterTypeArr = {filterType, filterType2};
        $VALUES = filterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterTypeArr);
    }

    public static FilterType valueOf(String str) {
        return (FilterType) Enum.valueOf(FilterType.class, str);
    }

    public FilterType(String str, int i) {
    }
}
