package com.ss.android.ugc.aweme.poi.mall.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class FilterLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterLevel[] $VALUES;
    public static final FilterLevel FIRST_LEVEL;
    public static final FilterLevel SECOND_LEVEL;

    public static EnumEntries<FilterLevel> getEntries() {
        return $ENTRIES;
    }

    public static FilterLevel[] values() {
        return (FilterLevel[]) $VALUES.clone();
    }

    static {
        FilterLevel filterLevel = new FilterLevel("FIRST_LEVEL", 0);
        FIRST_LEVEL = filterLevel;
        FilterLevel filterLevel2 = new FilterLevel("SECOND_LEVEL", 1);
        SECOND_LEVEL = filterLevel2;
        FilterLevel[] filterLevelArr = {filterLevel, filterLevel2};
        $VALUES = filterLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterLevelArr);
    }

    public static FilterLevel valueOf(String str) {
        return (FilterLevel) Enum.valueOf(FilterLevel.class, str);
    }

    public FilterLevel(String str, int i) {
    }
}
