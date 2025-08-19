package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class QueryState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QueryState[] $VALUES;
    public static final QueryState ERROR;
    public static final QueryState LOADING;
    public static final QueryState STREAMING;
    public static final QueryState SUCCESS;

    public static EnumEntries<QueryState> getEntries() {
        return $ENTRIES;
    }

    public static QueryState[] values() {
        return (QueryState[]) $VALUES.clone();
    }

    static {
        QueryState queryState = new QueryState("LOADING", 0);
        LOADING = queryState;
        QueryState queryState2 = new QueryState("STREAMING", 1);
        STREAMING = queryState2;
        QueryState queryState3 = new QueryState("SUCCESS", 2);
        SUCCESS = queryState3;
        QueryState queryState4 = new QueryState("ERROR", 3);
        ERROR = queryState4;
        QueryState[] queryStateArr = {queryState, queryState2, queryState3, queryState4};
        $VALUES = queryStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(queryStateArr);
    }

    public static QueryState valueOf(String str) {
        return (QueryState) Enum.valueOf(QueryState.class, str);
    }

    public QueryState(String str, int i) {
    }
}
