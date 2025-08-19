package com.ss.android.ugc.aweme.search.visualsearch.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class SearchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchType[] $VALUES;
    public static final SearchType NEW_PAGE;
    public static final SearchType RELOAD;
    public static final SearchType RETURN;

    public static EnumEntries<SearchType> getEntries() {
        return $ENTRIES;
    }

    public static SearchType[] values() {
        return (SearchType[]) $VALUES.clone();
    }

    static {
        SearchType searchType = new SearchType("RELOAD", 0);
        RELOAD = searchType;
        SearchType searchType2 = new SearchType("NEW_PAGE", 1);
        NEW_PAGE = searchType2;
        SearchType searchType3 = new SearchType("RETURN", 2);
        RETURN = searchType3;
        SearchType[] searchTypeArr = {searchType, searchType2, searchType3};
        $VALUES = searchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchTypeArr);
    }

    public static SearchType valueOf(String str) {
        return (SearchType) Enum.valueOf(SearchType.class, str);
    }

    public SearchType(String str, int i) {
    }
}
