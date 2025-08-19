package com.ss.android.ugc.aweme.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class FetchDataState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FetchDataState[] $VALUES;
    public static final FetchDataState FETCHING;
    public static final FetchDataState FETCH_ERROR;
    public static final FetchDataState FETCH_SUCCESS;
    public static final FetchDataState NO_FETCH;

    public static EnumEntries<FetchDataState> getEntries() {
        return $ENTRIES;
    }

    public static FetchDataState[] values() {
        return (FetchDataState[]) $VALUES.clone();
    }

    static {
        FetchDataState fetchDataState = new FetchDataState("NO_FETCH", 0);
        NO_FETCH = fetchDataState;
        FetchDataState fetchDataState2 = new FetchDataState("FETCHING", 1);
        FETCHING = fetchDataState2;
        FetchDataState fetchDataState3 = new FetchDataState("FETCH_ERROR", 2);
        FETCH_ERROR = fetchDataState3;
        FetchDataState fetchDataState4 = new FetchDataState("FETCH_SUCCESS", 3);
        FETCH_SUCCESS = fetchDataState4;
        FetchDataState[] fetchDataStateArr = {fetchDataState, fetchDataState2, fetchDataState3, fetchDataState4};
        $VALUES = fetchDataStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fetchDataStateArr);
    }

    public static FetchDataState valueOf(String str) {
        return (FetchDataState) Enum.valueOf(FetchDataState.class, str);
    }

    public FetchDataState(String str, int i) {
    }
}
