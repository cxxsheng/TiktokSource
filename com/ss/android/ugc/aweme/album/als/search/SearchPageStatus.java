package com.ss.android.ugc.aweme.album.als.search;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class SearchPageStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchPageStatus[] $VALUES;
    public static final SearchPageStatus DEFAULT_STATUS_PAGE;
    public static final SearchPageStatus EMPTY_STATUS_PAGE;
    public static final SearchPageStatus SEARCH_EMPTY_PAGE;
    public static final SearchPageStatus SEARCH_RESULT_PAGE;
    public static final SearchPageStatus SEARCH_TAG_RESULT_PAGE;

    public static EnumEntries<SearchPageStatus> getEntries() {
        return $ENTRIES;
    }

    public static SearchPageStatus[] values() {
        return (SearchPageStatus[]) $VALUES.clone();
    }

    static {
        SearchPageStatus searchPageStatus = new SearchPageStatus("EMPTY_STATUS_PAGE", 0);
        EMPTY_STATUS_PAGE = searchPageStatus;
        SearchPageStatus searchPageStatus2 = new SearchPageStatus("DEFAULT_STATUS_PAGE", 1);
        DEFAULT_STATUS_PAGE = searchPageStatus2;
        SearchPageStatus searchPageStatus3 = new SearchPageStatus("SEARCH_TAG_RESULT_PAGE", 2);
        SEARCH_TAG_RESULT_PAGE = searchPageStatus3;
        SearchPageStatus searchPageStatus4 = new SearchPageStatus("SEARCH_RESULT_PAGE", 3);
        SEARCH_RESULT_PAGE = searchPageStatus4;
        SearchPageStatus searchPageStatus5 = new SearchPageStatus("SEARCH_EMPTY_PAGE", 4);
        SEARCH_EMPTY_PAGE = searchPageStatus5;
        SearchPageStatus[] searchPageStatusArr = {searchPageStatus, searchPageStatus2, searchPageStatus3, searchPageStatus4, searchPageStatus5};
        $VALUES = searchPageStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchPageStatusArr);
    }

    public static SearchPageStatus valueOf(String str) {
        return (SearchPageStatus) Enum.valueOf(SearchPageStatus.class, str);
    }

    public SearchPageStatus(String str, int i) {
    }
}
