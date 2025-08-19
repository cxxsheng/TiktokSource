package com.ss.android.ugc.aweme.search.visualsearch.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class SearchHistoryStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchHistoryStatus[] $VALUES;
    public static final SearchHistoryStatus EMPTY;
    public static final SearchHistoryStatus ERROR;

    public static EnumEntries<SearchHistoryStatus> getEntries() {
        return $ENTRIES;
    }

    public static SearchHistoryStatus[] values() {
        return (SearchHistoryStatus[]) $VALUES.clone();
    }

    static {
        SearchHistoryStatus searchHistoryStatus = new SearchHistoryStatus("EMPTY", 0);
        EMPTY = searchHistoryStatus;
        SearchHistoryStatus searchHistoryStatus2 = new SearchHistoryStatus("ERROR", 1);
        ERROR = searchHistoryStatus2;
        SearchHistoryStatus[] searchHistoryStatusArr = {searchHistoryStatus, searchHistoryStatus2};
        $VALUES = searchHistoryStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchHistoryStatusArr);
    }

    public static SearchHistoryStatus valueOf(String str) {
        return (SearchHistoryStatus) Enum.valueOf(SearchHistoryStatus.class, str);
    }

    public SearchHistoryStatus(String str, int i) {
    }
}
