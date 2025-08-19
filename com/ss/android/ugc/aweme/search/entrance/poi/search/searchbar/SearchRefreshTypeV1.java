package com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SearchRefreshTypeV1 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchRefreshTypeV1[] $VALUES;
    public static final SearchRefreshTypeV1 GROUPON_ENTER_FRONTGROUND;
    public static final SearchRefreshTypeV1 GROUPON_FEED_LOAD_MORE;
    public static final SearchRefreshTypeV1 UNKNOWN;
    public final String value;

    public static EnumEntries<SearchRefreshTypeV1> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SearchRefreshTypeV1[] values() {
        return (SearchRefreshTypeV1[]) $VALUES.clone();
    }

    static {
        SearchRefreshTypeV1 searchRefreshTypeV1 = new SearchRefreshTypeV1("UNKNOWN", 0, "unknown");
        UNKNOWN = searchRefreshTypeV1;
        SearchRefreshTypeV1 searchRefreshTypeV12 = new SearchRefreshTypeV1("GROUPON_FEED_LOAD_MORE", 1, "groupon_feed_load_more");
        GROUPON_FEED_LOAD_MORE = searchRefreshTypeV12;
        SearchRefreshTypeV1 searchRefreshTypeV13 = new SearchRefreshTypeV1("GROUPON_ENTER_FRONTGROUND", 2, "groupon_enter_frontground");
        GROUPON_ENTER_FRONTGROUND = searchRefreshTypeV13;
        SearchRefreshTypeV1[] searchRefreshTypeV1Arr = {searchRefreshTypeV1, searchRefreshTypeV12, searchRefreshTypeV13};
        $VALUES = searchRefreshTypeV1Arr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchRefreshTypeV1Arr);
    }

    public static SearchRefreshTypeV1 valueOf(String str) {
        return (SearchRefreshTypeV1) Enum.valueOf(SearchRefreshTypeV1.class, str);
    }

    public SearchRefreshTypeV1(String str, int i, String str2) {
        this.value = str2;
    }
}
