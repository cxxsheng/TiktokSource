package com.ss.android.ugc.aweme.filter.repository.internal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FilterDownloadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterDownloadState[] $VALUES;
    public static final FilterDownloadState FAILED;
    public static final FilterDownloadState PENDING;
    public static final FilterDownloadState START;
    public static final FilterDownloadState SUCCESS;

    public static EnumEntries<FilterDownloadState> getEntries() {
        return $ENTRIES;
    }

    public static FilterDownloadState[] values() {
        return (FilterDownloadState[]) $VALUES.clone();
    }

    static {
        FilterDownloadState filterDownloadState = new FilterDownloadState("PENDING", 0);
        PENDING = filterDownloadState;
        FilterDownloadState filterDownloadState2 = new FilterDownloadState("START", 1);
        START = filterDownloadState2;
        FilterDownloadState filterDownloadState3 = new FilterDownloadState("SUCCESS", 2);
        SUCCESS = filterDownloadState3;
        FilterDownloadState filterDownloadState4 = new FilterDownloadState("FAILED", 3);
        FAILED = filterDownloadState4;
        FilterDownloadState[] filterDownloadStateArr = {filterDownloadState, filterDownloadState2, filterDownloadState3, filterDownloadState4};
        $VALUES = filterDownloadStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterDownloadStateArr);
    }

    public static FilterDownloadState valueOf(String str) {
        return (FilterDownloadState) Enum.valueOf(FilterDownloadState.class, str);
    }

    public FilterDownloadState(String str, int i) {
    }
}
