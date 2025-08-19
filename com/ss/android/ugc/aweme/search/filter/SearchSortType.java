package com.ss.android.ugc.aweme.search.filter;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SearchSortType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchSortType[] $VALUES;
    public static final SearchSortType SORT_DIGG;
    public static final SearchSortType SORT_GENERAL;
    public static final SearchSortType SORT_PUBLISH_TIME;
    public final String value;

    public static EnumEntries<SearchSortType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SearchSortType[] values() {
        return (SearchSortType[]) $VALUES.clone();
    }

    static {
        SearchSortType searchSortType = new SearchSortType("SORT_GENERAL", 0, "0");
        SORT_GENERAL = searchSortType;
        SearchSortType searchSortType2 = new SearchSortType("SORT_DIGG", 1, ProfileManager.VERSION);
        SORT_DIGG = searchSortType2;
        SearchSortType searchSortType3 = new SearchSortType("SORT_PUBLISH_TIME", 2, "2");
        SORT_PUBLISH_TIME = searchSortType3;
        SearchSortType[] searchSortTypeArr = {searchSortType, searchSortType2, searchSortType3};
        $VALUES = searchSortTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchSortTypeArr);
    }

    public static SearchSortType valueOf(String str) {
        return (SearchSortType) Enum.valueOf(SearchSortType.class, str);
    }

    public SearchSortType(String str, int i, String str2) {
        this.value = str2;
    }
}
