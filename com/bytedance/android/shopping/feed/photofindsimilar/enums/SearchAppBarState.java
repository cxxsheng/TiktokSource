package com.bytedance.android.shopping.feed.photofindsimilar.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class SearchAppBarState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchAppBarState[] $VALUES;
    public static final SearchAppBarState COLLAPSED;
    public static final SearchAppBarState EXPANDED;
    public static final SearchAppBarState IDLE;
    public final String state;

    public static EnumEntries<SearchAppBarState> getEntries() {
        return $ENTRIES;
    }

    public final String getState() {
        return this.state;
    }

    public static SearchAppBarState[] values() {
        return (SearchAppBarState[]) $VALUES.clone();
    }

    static {
        SearchAppBarState searchAppBarState = new SearchAppBarState("EXPANDED", 0, "EXPANDED");
        EXPANDED = searchAppBarState;
        SearchAppBarState searchAppBarState2 = new SearchAppBarState("COLLAPSED", 1, "COLLAPSED");
        COLLAPSED = searchAppBarState2;
        SearchAppBarState searchAppBarState3 = new SearchAppBarState("IDLE", 2, "IDLE");
        IDLE = searchAppBarState3;
        SearchAppBarState[] searchAppBarStateArr = {searchAppBarState, searchAppBarState2, searchAppBarState3};
        $VALUES = searchAppBarStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchAppBarStateArr);
    }

    public static SearchAppBarState valueOf(String str) {
        return (SearchAppBarState) Enum.valueOf(SearchAppBarState.class, str);
    }

    public SearchAppBarState(String str, int i, String str2) {
        this.state = str2;
    }
}
