package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class SearchRequestTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchRequestTrigger[] $VALUES;
    public static final SearchRequestTrigger AFTER_LOCATE_REFETCH;
    public static final SearchRequestTrigger AI_ENTITY;
    public static final SearchRequestTrigger AI_RECOMMEND;
    public static final SearchRequestTrigger AI_REFRESH;
    public static final SearchRequestTrigger AI_SEARCH_ORIGINAL;
    public static final SearchRequestTrigger CLICK_CORRECT_WORD;
    public static final SearchRequestTrigger CLICK_GUIDE_SEARCH_WORD;
    public static final SearchRequestTrigger EXPAND_LOAD_MORE;
    public static final SearchRequestTrigger EXP_FILTER_CHANGE;
    public static final SearchRequestTrigger FILTER_BOARD_SEARCH;
    public static final SearchRequestTrigger FILTER_BOARD_SEARCH_WITH_CUSTOMIZE_SORT_PARAM;
    public static final SearchRequestTrigger FRAGMENT_ONCREATE;
    public static final SearchRequestTrigger GENERAL_REQUEST_LOCATION_REFETCH;
    public static final SearchRequestTrigger INNER_LOAD_MORE;
    public static final SearchRequestTrigger INNER_REFRESH;
    public static final SearchRequestTrigger LOAD_MORE;
    public static final SearchRequestTrigger LOGIN_STATUS_CHANGE;
    public static final SearchRequestTrigger LOGIN_SUCCESS;
    public static final SearchRequestTrigger MIX_POP_REQUEST_LOCATION_REFETCH;
    public static final SearchRequestTrigger POI_ADDRESS_CHANGE;
    public static final SearchRequestTrigger POI_DATE_EDIT_BOARD_RESUME;
    public static final SearchRequestTrigger POI_REQUEST_LOCATION_REFETCH;
    public static final SearchRequestTrigger PREDICT_DOWNGRADE_RETRY;
    public static final SearchRequestTrigger PREFETCH;
    public static final SearchRequestTrigger PULL_REFRESH;
    public static final SearchRequestTrigger RAW_REQUEST;
    public static final SearchRequestTrigger SET_SEARCH_KEYWORD;
    public static final SearchRequestTrigger SET_USER_VISIBLE_HINT;
    public static final SearchRequestTrigger STATUS_VIEW_RETRY;
    public static final SearchRequestTrigger SWITCH_COLUMN_TYPE;
    public static final SearchRequestTrigger VISUAL_INTERMEDIATE_RELOAD;

    public static EnumEntries<SearchRequestTrigger> getEntries() {
        return $ENTRIES;
    }

    public static SearchRequestTrigger[] values() {
        return (SearchRequestTrigger[]) $VALUES.clone();
    }

    static {
        SearchRequestTrigger searchRequestTrigger = new SearchRequestTrigger("PULL_REFRESH", 0);
        PULL_REFRESH = searchRequestTrigger;
        SearchRequestTrigger searchRequestTrigger2 = new SearchRequestTrigger("CLICK_CORRECT_WORD", 1);
        CLICK_CORRECT_WORD = searchRequestTrigger2;
        SearchRequestTrigger searchRequestTrigger3 = new SearchRequestTrigger("CLICK_GUIDE_SEARCH_WORD", 2);
        CLICK_GUIDE_SEARCH_WORD = searchRequestTrigger3;
        SearchRequestTrigger searchRequestTrigger4 = new SearchRequestTrigger("AFTER_LOCATE_REFETCH", 3);
        AFTER_LOCATE_REFETCH = searchRequestTrigger4;
        SearchRequestTrigger searchRequestTrigger5 = new SearchRequestTrigger("STATUS_VIEW_RETRY", 4);
        STATUS_VIEW_RETRY = searchRequestTrigger5;
        SearchRequestTrigger searchRequestTrigger6 = new SearchRequestTrigger("POI_ADDRESS_CHANGE", 5);
        POI_ADDRESS_CHANGE = searchRequestTrigger6;
        SearchRequestTrigger searchRequestTrigger7 = new SearchRequestTrigger("LOGIN_STATUS_CHANGE", 6);
        LOGIN_STATUS_CHANGE = searchRequestTrigger7;
        SearchRequestTrigger searchRequestTrigger8 = new SearchRequestTrigger("LOGIN_SUCCESS", 7);
        LOGIN_SUCCESS = searchRequestTrigger8;
        SearchRequestTrigger searchRequestTrigger9 = new SearchRequestTrigger("EXP_FILTER_CHANGE", 8);
        EXP_FILTER_CHANGE = searchRequestTrigger9;
        SearchRequestTrigger searchRequestTrigger10 = new SearchRequestTrigger("SET_SEARCH_KEYWORD", 9);
        SET_SEARCH_KEYWORD = searchRequestTrigger10;
        SearchRequestTrigger searchRequestTrigger11 = new SearchRequestTrigger("SET_USER_VISIBLE_HINT", 10);
        SET_USER_VISIBLE_HINT = searchRequestTrigger11;
        SearchRequestTrigger searchRequestTrigger12 = new SearchRequestTrigger("FRAGMENT_ONCREATE", 11);
        FRAGMENT_ONCREATE = searchRequestTrigger12;
        SearchRequestTrigger searchRequestTrigger13 = new SearchRequestTrigger("LOAD_MORE", 12);
        LOAD_MORE = searchRequestTrigger13;
        SearchRequestTrigger searchRequestTrigger14 = new SearchRequestTrigger("INNER_REFRESH", 13);
        INNER_REFRESH = searchRequestTrigger14;
        SearchRequestTrigger searchRequestTrigger15 = new SearchRequestTrigger("INNER_LOAD_MORE", 14);
        INNER_LOAD_MORE = searchRequestTrigger15;
        SearchRequestTrigger searchRequestTrigger16 = new SearchRequestTrigger("PREFETCH", 15);
        PREFETCH = searchRequestTrigger16;
        SearchRequestTrigger searchRequestTrigger17 = new SearchRequestTrigger("PREDICT_DOWNGRADE_RETRY", 16);
        PREDICT_DOWNGRADE_RETRY = searchRequestTrigger17;
        SearchRequestTrigger searchRequestTrigger18 = new SearchRequestTrigger("GENERAL_REQUEST_LOCATION_REFETCH", 17);
        GENERAL_REQUEST_LOCATION_REFETCH = searchRequestTrigger18;
        SearchRequestTrigger searchRequestTrigger19 = new SearchRequestTrigger("POI_REQUEST_LOCATION_REFETCH", 18);
        POI_REQUEST_LOCATION_REFETCH = searchRequestTrigger19;
        SearchRequestTrigger searchRequestTrigger20 = new SearchRequestTrigger("AI_REFRESH", 19);
        AI_REFRESH = searchRequestTrigger20;
        SearchRequestTrigger searchRequestTrigger21 = new SearchRequestTrigger("AI_RECOMMEND", 20);
        AI_RECOMMEND = searchRequestTrigger21;
        SearchRequestTrigger searchRequestTrigger22 = new SearchRequestTrigger("AI_ENTITY", 21);
        AI_ENTITY = searchRequestTrigger22;
        SearchRequestTrigger searchRequestTrigger23 = new SearchRequestTrigger("MIX_POP_REQUEST_LOCATION_REFETCH", 22);
        MIX_POP_REQUEST_LOCATION_REFETCH = searchRequestTrigger23;
        SearchRequestTrigger searchRequestTrigger24 = new SearchRequestTrigger("POI_DATE_EDIT_BOARD_RESUME", 23);
        POI_DATE_EDIT_BOARD_RESUME = searchRequestTrigger24;
        SearchRequestTrigger searchRequestTrigger25 = new SearchRequestTrigger("FILTER_BOARD_SEARCH", 24);
        FILTER_BOARD_SEARCH = searchRequestTrigger25;
        SearchRequestTrigger searchRequestTrigger26 = new SearchRequestTrigger("FILTER_BOARD_SEARCH_WITH_CUSTOMIZE_SORT_PARAM", 25);
        FILTER_BOARD_SEARCH_WITH_CUSTOMIZE_SORT_PARAM = searchRequestTrigger26;
        SearchRequestTrigger searchRequestTrigger27 = new SearchRequestTrigger("VISUAL_INTERMEDIATE_RELOAD", 26);
        VISUAL_INTERMEDIATE_RELOAD = searchRequestTrigger27;
        SearchRequestTrigger searchRequestTrigger28 = new SearchRequestTrigger("SWITCH_COLUMN_TYPE", 27);
        SWITCH_COLUMN_TYPE = searchRequestTrigger28;
        SearchRequestTrigger searchRequestTrigger29 = new SearchRequestTrigger("EXPAND_LOAD_MORE", 28);
        EXPAND_LOAD_MORE = searchRequestTrigger29;
        SearchRequestTrigger searchRequestTrigger30 = new SearchRequestTrigger("RAW_REQUEST", 29);
        RAW_REQUEST = searchRequestTrigger30;
        SearchRequestTrigger searchRequestTrigger31 = new SearchRequestTrigger("AI_SEARCH_ORIGINAL", 30);
        AI_SEARCH_ORIGINAL = searchRequestTrigger31;
        SearchRequestTrigger[] searchRequestTriggerArr = {searchRequestTrigger, searchRequestTrigger2, searchRequestTrigger3, searchRequestTrigger4, searchRequestTrigger5, searchRequestTrigger6, searchRequestTrigger7, searchRequestTrigger8, searchRequestTrigger9, searchRequestTrigger10, searchRequestTrigger11, searchRequestTrigger12, searchRequestTrigger13, searchRequestTrigger14, searchRequestTrigger15, searchRequestTrigger16, searchRequestTrigger17, searchRequestTrigger18, searchRequestTrigger19, searchRequestTrigger20, searchRequestTrigger21, searchRequestTrigger22, searchRequestTrigger23, searchRequestTrigger24, searchRequestTrigger25, searchRequestTrigger26, searchRequestTrigger27, searchRequestTrigger28, searchRequestTrigger29, searchRequestTrigger30, searchRequestTrigger31};
        $VALUES = searchRequestTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchRequestTriggerArr);
    }

    public static SearchRequestTrigger valueOf(String str) {
        return (SearchRequestTrigger) Enum.valueOf(SearchRequestTrigger.class, str);
    }

    public SearchRequestTrigger(String str, int i) {
    }
}
