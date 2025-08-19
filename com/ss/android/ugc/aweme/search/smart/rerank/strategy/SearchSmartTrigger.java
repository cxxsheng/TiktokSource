package com.ss.android.ugc.aweme.search.smart.rerank.strategy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class SearchSmartTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchSmartTrigger[] $VALUES;
    public static final SearchSmartTrigger EXIT_INNER_FEED;
    public static final SearchSmartTrigger LOAD_MORE;
    public static final SearchSmartTrigger LOAD_MORE_WAIT_FEATURE_CENTER;
    public static final SearchSmartTrigger ON_DESTROY;
    public static final SearchSmartTrigger ON_PAUSE;
    public static final SearchSmartTrigger PULL_REFRESH;
    public static final SearchSmartTrigger PULL_REFRESH_WAIT_FEATURE_CENTER;
    public static final SearchSmartTrigger REFRESH;
    public static final SearchSmartTrigger REFRESH_VIEW_DRAW_END;
    public static final SearchSmartTrigger REFRESH_WAIT_FEATURE_CENTER;
    public static final SearchSmartTrigger SCROLL_PAUSE;
    public static final SearchSmartTrigger SCROLL_START;
    public static final SearchSmartTrigger WILL_LOAD_MORE;
    public final String trigger;

    public static EnumEntries<SearchSmartTrigger> getEntries() {
        return $ENTRIES;
    }

    public final String getTrigger() {
        return this.trigger;
    }

    public static SearchSmartTrigger[] values() {
        return (SearchSmartTrigger[]) $VALUES.clone();
    }

    static {
        SearchSmartTrigger searchSmartTrigger = new SearchSmartTrigger("ON_DESTROY", 0, "on_destroy");
        ON_DESTROY = searchSmartTrigger;
        SearchSmartTrigger searchSmartTrigger2 = new SearchSmartTrigger("ON_PAUSE", 1, "on_pause");
        ON_PAUSE = searchSmartTrigger2;
        SearchSmartTrigger searchSmartTrigger3 = new SearchSmartTrigger("REFRESH", 2, "search");
        REFRESH = searchSmartTrigger3;
        SearchSmartTrigger searchSmartTrigger4 = new SearchSmartTrigger("LOAD_MORE", 3, "load_more");
        LOAD_MORE = searchSmartTrigger4;
        SearchSmartTrigger searchSmartTrigger5 = new SearchSmartTrigger("PULL_REFRESH", 4, "pull_refresh");
        PULL_REFRESH = searchSmartTrigger5;
        SearchSmartTrigger searchSmartTrigger6 = new SearchSmartTrigger("SCROLL_PAUSE", 5, "slide_end");
        SCROLL_PAUSE = searchSmartTrigger6;
        SearchSmartTrigger searchSmartTrigger7 = new SearchSmartTrigger("SCROLL_START", 6, "scroll_start");
        SCROLL_START = searchSmartTrigger7;
        SearchSmartTrigger searchSmartTrigger8 = new SearchSmartTrigger("EXIT_INNER_FEED", 7, "exit_inner_feed");
        EXIT_INNER_FEED = searchSmartTrigger8;
        SearchSmartTrigger searchSmartTrigger9 = new SearchSmartTrigger("WILL_LOAD_MORE", 8, "will_load_more");
        WILL_LOAD_MORE = searchSmartTrigger9;
        SearchSmartTrigger searchSmartTrigger10 = new SearchSmartTrigger("REFRESH_WAIT_FEATURE_CENTER", 9, "search");
        REFRESH_WAIT_FEATURE_CENTER = searchSmartTrigger10;
        SearchSmartTrigger searchSmartTrigger11 = new SearchSmartTrigger("LOAD_MORE_WAIT_FEATURE_CENTER", 10, "load_more");
        LOAD_MORE_WAIT_FEATURE_CENTER = searchSmartTrigger11;
        SearchSmartTrigger searchSmartTrigger12 = new SearchSmartTrigger("PULL_REFRESH_WAIT_FEATURE_CENTER", 11, "pull_refresh");
        PULL_REFRESH_WAIT_FEATURE_CENTER = searchSmartTrigger12;
        SearchSmartTrigger searchSmartTrigger13 = new SearchSmartTrigger("REFRESH_VIEW_DRAW_END", 12, "refresh_view_draw_end");
        REFRESH_VIEW_DRAW_END = searchSmartTrigger13;
        SearchSmartTrigger[] searchSmartTriggerArr = {searchSmartTrigger, searchSmartTrigger2, searchSmartTrigger3, searchSmartTrigger4, searchSmartTrigger5, searchSmartTrigger6, searchSmartTrigger7, searchSmartTrigger8, searchSmartTrigger9, searchSmartTrigger10, searchSmartTrigger11, searchSmartTrigger12, searchSmartTrigger13};
        $VALUES = searchSmartTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchSmartTriggerArr);
    }

    public static SearchSmartTrigger valueOf(String str) {
        return (SearchSmartTrigger) Enum.valueOf(SearchSmartTrigger.class, str);
    }

    public SearchSmartTrigger(String str, int i, String str2) {
        this.trigger = str2;
    }
}
