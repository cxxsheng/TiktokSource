package com.ss.android.ugc.aweme.search.visualsearch.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class HistoryState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HistoryState[] $VALUES;
    public static final HistoryState CLEAR;
    public static final HistoryState DELETE;
    public static final HistoryState EMPTY;
    public static final HistoryState ERROR;
    public static final HistoryState NORMAL;

    public static EnumEntries<HistoryState> getEntries() {
        return $ENTRIES;
    }

    public static HistoryState[] values() {
        return (HistoryState[]) $VALUES.clone();
    }

    static {
        HistoryState historyState = new HistoryState("NORMAL", 0);
        NORMAL = historyState;
        HistoryState historyState2 = new HistoryState("DELETE", 1);
        DELETE = historyState2;
        HistoryState historyState3 = new HistoryState("CLEAR", 2);
        CLEAR = historyState3;
        HistoryState historyState4 = new HistoryState("EMPTY", 3);
        EMPTY = historyState4;
        HistoryState historyState5 = new HistoryState("ERROR", 4);
        ERROR = historyState5;
        HistoryState[] historyStateArr = {historyState, historyState2, historyState3, historyState4, historyState5};
        $VALUES = historyStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(historyStateArr);
    }

    public static HistoryState valueOf(String str) {
        return (HistoryState) Enum.valueOf(HistoryState.class, str);
    }

    public HistoryState(String str, int i) {
    }
}
