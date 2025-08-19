package com.ss.android.ugc.aweme.search.filter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SearchFilterDurationTime {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchFilterDurationTime[] $VALUES;
    public static final SearchFilterDurationTime LIMIT_1;
    public static final SearchFilterDurationTime LIMIT_2;
    public static final SearchFilterDurationTime LIMIT_3;
    public static final SearchFilterDurationTime LIMIT_NO;
    public final String value;

    public static EnumEntries<SearchFilterDurationTime> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SearchFilterDurationTime[] values() {
        return (SearchFilterDurationTime[]) $VALUES.clone();
    }

    static {
        SearchFilterDurationTime searchFilterDurationTime = new SearchFilterDurationTime("LIMIT_NO", 0, "");
        LIMIT_NO = searchFilterDurationTime;
        SearchFilterDurationTime searchFilterDurationTime2 = new SearchFilterDurationTime("LIMIT_1", 1, "0-1");
        LIMIT_1 = searchFilterDurationTime2;
        SearchFilterDurationTime searchFilterDurationTime3 = new SearchFilterDurationTime("LIMIT_2", 2, "1-5");
        LIMIT_2 = searchFilterDurationTime3;
        SearchFilterDurationTime searchFilterDurationTime4 = new SearchFilterDurationTime("LIMIT_3", 3, "5-100000");
        LIMIT_3 = searchFilterDurationTime4;
        SearchFilterDurationTime[] searchFilterDurationTimeArr = {searchFilterDurationTime, searchFilterDurationTime2, searchFilterDurationTime3, searchFilterDurationTime4};
        $VALUES = searchFilterDurationTimeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchFilterDurationTimeArr);
    }

    public static SearchFilterDurationTime valueOf(String str) {
        return (SearchFilterDurationTime) Enum.valueOf(SearchFilterDurationTime.class, str);
    }

    public SearchFilterDurationTime(String str, int i, String str2) {
        this.value = str2;
    }
}
