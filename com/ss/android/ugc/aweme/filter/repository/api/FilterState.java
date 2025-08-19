package com.ss.android.ugc.aweme.filter.repository.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class FilterState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterState[] $VALUES;
    public static final FilterState FILTER_STATE_DOWNLOADING;
    public static final FilterState FILTER_STATE_DOWNLOAD_FAILED;
    public static final FilterState FILTER_STATE_DOWNLOAD_SUCCESS;
    public static final FilterState FILTER_STATE_NOT_DOWNLOAD;
    public static final FilterState FILTER_STATE_UNKNOWN;

    public static EnumEntries<FilterState> getEntries() {
        return $ENTRIES;
    }

    public static FilterState[] values() {
        return (FilterState[]) $VALUES.clone();
    }

    static {
        FilterState filterState = new FilterState("FILTER_STATE_UNKNOWN", 0);
        FILTER_STATE_UNKNOWN = filterState;
        FilterState filterState2 = new FilterState("FILTER_STATE_NOT_DOWNLOAD", 1);
        FILTER_STATE_NOT_DOWNLOAD = filterState2;
        FilterState filterState3 = new FilterState("FILTER_STATE_DOWNLOADING", 2);
        FILTER_STATE_DOWNLOADING = filterState3;
        FilterState filterState4 = new FilterState("FILTER_STATE_DOWNLOAD_SUCCESS", 3);
        FILTER_STATE_DOWNLOAD_SUCCESS = filterState4;
        FilterState filterState5 = new FilterState("FILTER_STATE_DOWNLOAD_FAILED", 4);
        FILTER_STATE_DOWNLOAD_FAILED = filterState5;
        FilterState[] filterStateArr = {filterState, filterState2, filterState3, filterState4, filterState5};
        $VALUES = filterStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterStateArr);
    }

    public static FilterState valueOf(String str) {
        return (FilterState) Enum.valueOf(FilterState.class, str);
    }

    public FilterState(String str, int i) {
    }
}
