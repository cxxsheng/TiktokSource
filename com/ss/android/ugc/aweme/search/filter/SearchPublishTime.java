package com.ss.android.ugc.aweme.search.filter;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class SearchPublishTime {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchPublishTime[] $VALUES;
    public static final SearchPublishTime LIMIT_HALF_YEAR;
    public static final SearchPublishTime LIMIT_NO;
    public static final SearchPublishTime LIMIT_ONE;
    public static final SearchPublishTime LIMIT_SEVEN;
    public final String value;

    public static EnumEntries<SearchPublishTime> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SearchPublishTime[] values() {
        return (SearchPublishTime[]) $VALUES.clone();
    }

    static {
        SearchPublishTime searchPublishTime = new SearchPublishTime("LIMIT_NO", 0, "0");
        LIMIT_NO = searchPublishTime;
        SearchPublishTime searchPublishTime2 = new SearchPublishTime("LIMIT_ONE", 1, ProfileManager.VERSION);
        LIMIT_ONE = searchPublishTime2;
        SearchPublishTime searchPublishTime3 = new SearchPublishTime("LIMIT_SEVEN", 2, "7");
        LIMIT_SEVEN = searchPublishTime3;
        SearchPublishTime searchPublishTime4 = new SearchPublishTime("LIMIT_HALF_YEAR", 3, "183");
        LIMIT_HALF_YEAR = searchPublishTime4;
        SearchPublishTime[] searchPublishTimeArr = {searchPublishTime, searchPublishTime2, searchPublishTime3, searchPublishTime4};
        $VALUES = searchPublishTimeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchPublishTimeArr);
    }

    public static SearchPublishTime valueOf(String str) {
        return (SearchPublishTime) Enum.valueOf(SearchPublishTime.class, str);
    }

    public SearchPublishTime(String str, int i, String str2) {
        this.value = str2;
    }
}
