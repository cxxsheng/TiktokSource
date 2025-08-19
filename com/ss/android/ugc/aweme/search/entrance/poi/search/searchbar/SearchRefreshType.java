package com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class SearchRefreshType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchRefreshType[] $VALUES;
    public static final SearchRefreshType CACHE_USE;
    public static final SearchRefreshType CLICK_ITEM;
    public static final SearchRefreshType CLICK_SEARCH_BAR;
    public static final SearchRefreshType ENTER_NEARBY;
    public static final SearchRefreshType SCROLL_X_ITEM;
    public static final SearchRefreshType UNKNOWN;
    public static final SearchRefreshType USER_REQUEST;
    public final String value;

    public static EnumEntries<SearchRefreshType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SearchRefreshType[] values() {
        return (SearchRefreshType[]) $VALUES.clone();
    }

    static {
        SearchRefreshType searchRefreshType = new SearchRefreshType("UNKNOWN", 0, "unknown");
        UNKNOWN = searchRefreshType;
        SearchRefreshType searchRefreshType2 = new SearchRefreshType("CLICK_SEARCH_BAR", 1, "click_search_bar");
        CLICK_SEARCH_BAR = searchRefreshType2;
        SearchRefreshType searchRefreshType3 = new SearchRefreshType("CLICK_ITEM", 2, "click_item");
        CLICK_ITEM = searchRefreshType3;
        SearchRefreshType searchRefreshType4 = new SearchRefreshType("SCROLL_X_ITEM", 3, "scroll_x_item");
        SCROLL_X_ITEM = searchRefreshType4;
        SearchRefreshType searchRefreshType5 = new SearchRefreshType("USER_REQUEST", 4, "user_request");
        USER_REQUEST = searchRefreshType5;
        SearchRefreshType searchRefreshType6 = new SearchRefreshType("ENTER_NEARBY", 5, "enter_nearby");
        ENTER_NEARBY = searchRefreshType6;
        SearchRefreshType searchRefreshType7 = new SearchRefreshType("CACHE_USE", 6, "cache_use");
        CACHE_USE = searchRefreshType7;
        SearchRefreshType[] searchRefreshTypeArr = {searchRefreshType, searchRefreshType2, searchRefreshType3, searchRefreshType4, searchRefreshType5, searchRefreshType6, searchRefreshType7};
        $VALUES = searchRefreshTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchRefreshTypeArr);
    }

    public static SearchRefreshType valueOf(String str) {
        return (SearchRefreshType) Enum.valueOf(SearchRefreshType.class, str);
    }

    public SearchRefreshType(String str, int i, String str2) {
        this.value = str2;
    }
}
