package com.ss.android.ugc.aweme.feed.double_column.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SearchBarState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchBarState[] $VALUES;
    public static final SearchBarState EXPAND;
    public static final SearchBarState FOLD;
    public static final SearchBarState MIDDLE;

    public static EnumEntries<SearchBarState> getEntries() {
        return $ENTRIES;
    }

    public static SearchBarState[] values() {
        return (SearchBarState[]) $VALUES.clone();
    }

    static {
        SearchBarState searchBarState = new SearchBarState("EXPAND", 0);
        EXPAND = searchBarState;
        SearchBarState searchBarState2 = new SearchBarState("FOLD", 1);
        FOLD = searchBarState2;
        SearchBarState searchBarState3 = new SearchBarState("MIDDLE", 2);
        MIDDLE = searchBarState3;
        SearchBarState[] searchBarStateArr = {searchBarState, searchBarState2, searchBarState3};
        $VALUES = searchBarStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchBarStateArr);
    }

    public static SearchBarState valueOf(String str) {
        return (SearchBarState) Enum.valueOf(SearchBarState.class, str);
    }

    public SearchBarState(String str, int i) {
    }
}
