package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SearchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchType[] $VALUES;
    public static final SearchType IMAGE_SEARCH;
    public static final SearchType QUERY_SEARCH;
    public final String type;

    public static EnumEntries<SearchType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static SearchType[] values() {
        return (SearchType[]) $VALUES.clone();
    }

    static {
        SearchType searchType = new SearchType("QUERY_SEARCH", 0, "query_search");
        QUERY_SEARCH = searchType;
        SearchType searchType2 = new SearchType("IMAGE_SEARCH", 1, "image_search");
        IMAGE_SEARCH = searchType2;
        SearchType[] searchTypeArr = {searchType, searchType2};
        $VALUES = searchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchTypeArr);
    }

    public static SearchType valueOf(String str) {
        return (SearchType) Enum.valueOf(SearchType.class, str);
    }

    public SearchType(String str, int i, String str2) {
        this.type = str2;
    }
}
