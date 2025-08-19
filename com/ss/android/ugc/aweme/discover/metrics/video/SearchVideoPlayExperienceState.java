package com.ss.android.ugc.aweme.discover.metrics.video;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class SearchVideoPlayExperienceState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchVideoPlayExperienceState[] $VALUES;
    public static final SearchVideoPlayExperienceState ALBUM_LOAD_FAILED;
    public static final SearchVideoPlayExperienceState ALBUM_LOAD_SUCCESS;
    public static final SearchVideoPlayExperienceState ALBUM_START_LOAD;
    public static final SearchVideoPlayExperienceState CLICK_TO_INNER;
    public static final SearchVideoPlayExperienceState CLICK_TO_INNER_PLAY_CANCEL;
    public static final SearchVideoPlayExperienceState CLICK_TO_INNER_PLAY_FAILED;
    public static final SearchVideoPlayExperienceState CLICK_TO_INNER_PLAY_SUCCESS;
    public static final SearchVideoPlayExperienceState CLICK_TO_INNER_TRAN_FAILED;
    public static final SearchVideoPlayExperienceState CLICK_TO_INNER_TRAN_SUCCESS;
    public static final SearchVideoPlayExperienceState INNER_SCROLL_PLAY;
    public static final SearchVideoPlayExperienceState INNER_SCROLL_PLAY_CANCEL;
    public static final SearchVideoPlayExperienceState INNER_SCROLL_PLAY_FAILED;
    public static final SearchVideoPlayExperienceState INNER_SCROLL_PLAY_FIRST_FRAME;
    public static final SearchVideoPlayExperienceState INNER_SCROLL_PLAY_STOP;
    public static final SearchVideoPlayExperienceState INNER_SCROLL_PLAY_SUCCESS;
    public static final SearchVideoPlayExperienceState OUTER_SCROLL_PLAY;
    public static final SearchVideoPlayExperienceState OUTER_SCROLL_PLAY_CANCEL;
    public static final SearchVideoPlayExperienceState OUTER_SCROLL_PLAY_FAILED;
    public static final SearchVideoPlayExperienceState OUTER_SCROLL_PLAY_FIRST_FRAME;
    public static final SearchVideoPlayExperienceState OUTER_SCROLL_PLAY_STOP;
    public static final SearchVideoPlayExperienceState OUTER_SCROLL_PLAY_SUCCESS;

    public static EnumEntries<SearchVideoPlayExperienceState> getEntries() {
        return $ENTRIES;
    }

    public static SearchVideoPlayExperienceState[] values() {
        return (SearchVideoPlayExperienceState[]) $VALUES.clone();
    }

    static {
        SearchVideoPlayExperienceState searchVideoPlayExperienceState = new SearchVideoPlayExperienceState("CLICK_TO_INNER", 0);
        CLICK_TO_INNER = searchVideoPlayExperienceState;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState2 = new SearchVideoPlayExperienceState("CLICK_TO_INNER_TRAN_SUCCESS", 1);
        CLICK_TO_INNER_TRAN_SUCCESS = searchVideoPlayExperienceState2;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState3 = new SearchVideoPlayExperienceState("CLICK_TO_INNER_TRAN_FAILED", 2);
        CLICK_TO_INNER_TRAN_FAILED = searchVideoPlayExperienceState3;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState4 = new SearchVideoPlayExperienceState("CLICK_TO_INNER_PLAY_SUCCESS", 3);
        CLICK_TO_INNER_PLAY_SUCCESS = searchVideoPlayExperienceState4;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState5 = new SearchVideoPlayExperienceState("CLICK_TO_INNER_PLAY_FAILED", 4);
        CLICK_TO_INNER_PLAY_FAILED = searchVideoPlayExperienceState5;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState6 = new SearchVideoPlayExperienceState("CLICK_TO_INNER_PLAY_CANCEL", 5);
        CLICK_TO_INNER_PLAY_CANCEL = searchVideoPlayExperienceState6;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState7 = new SearchVideoPlayExperienceState("INNER_SCROLL_PLAY", 6);
        INNER_SCROLL_PLAY = searchVideoPlayExperienceState7;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState8 = new SearchVideoPlayExperienceState("INNER_SCROLL_PLAY_SUCCESS", 7);
        INNER_SCROLL_PLAY_SUCCESS = searchVideoPlayExperienceState8;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState9 = new SearchVideoPlayExperienceState("INNER_SCROLL_PLAY_FIRST_FRAME", 8);
        INNER_SCROLL_PLAY_FIRST_FRAME = searchVideoPlayExperienceState9;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState10 = new SearchVideoPlayExperienceState("INNER_SCROLL_PLAY_FAILED", 9);
        INNER_SCROLL_PLAY_FAILED = searchVideoPlayExperienceState10;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState11 = new SearchVideoPlayExperienceState("INNER_SCROLL_PLAY_CANCEL", 10);
        INNER_SCROLL_PLAY_CANCEL = searchVideoPlayExperienceState11;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState12 = new SearchVideoPlayExperienceState("INNER_SCROLL_PLAY_STOP", 11);
        INNER_SCROLL_PLAY_STOP = searchVideoPlayExperienceState12;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState13 = new SearchVideoPlayExperienceState("OUTER_SCROLL_PLAY", 12);
        OUTER_SCROLL_PLAY = searchVideoPlayExperienceState13;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState14 = new SearchVideoPlayExperienceState("OUTER_SCROLL_PLAY_FIRST_FRAME", 13);
        OUTER_SCROLL_PLAY_FIRST_FRAME = searchVideoPlayExperienceState14;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState15 = new SearchVideoPlayExperienceState("OUTER_SCROLL_PLAY_SUCCESS", 14);
        OUTER_SCROLL_PLAY_SUCCESS = searchVideoPlayExperienceState15;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState16 = new SearchVideoPlayExperienceState("OUTER_SCROLL_PLAY_FAILED", 15);
        OUTER_SCROLL_PLAY_FAILED = searchVideoPlayExperienceState16;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState17 = new SearchVideoPlayExperienceState("OUTER_SCROLL_PLAY_CANCEL", 16);
        OUTER_SCROLL_PLAY_CANCEL = searchVideoPlayExperienceState17;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState18 = new SearchVideoPlayExperienceState("OUTER_SCROLL_PLAY_STOP", 17);
        OUTER_SCROLL_PLAY_STOP = searchVideoPlayExperienceState18;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState19 = new SearchVideoPlayExperienceState("ALBUM_START_LOAD", 18);
        ALBUM_START_LOAD = searchVideoPlayExperienceState19;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState20 = new SearchVideoPlayExperienceState("ALBUM_LOAD_SUCCESS", 19);
        ALBUM_LOAD_SUCCESS = searchVideoPlayExperienceState20;
        SearchVideoPlayExperienceState searchVideoPlayExperienceState21 = new SearchVideoPlayExperienceState("ALBUM_LOAD_FAILED", 20);
        ALBUM_LOAD_FAILED = searchVideoPlayExperienceState21;
        SearchVideoPlayExperienceState[] searchVideoPlayExperienceStateArr = {searchVideoPlayExperienceState, searchVideoPlayExperienceState2, searchVideoPlayExperienceState3, searchVideoPlayExperienceState4, searchVideoPlayExperienceState5, searchVideoPlayExperienceState6, searchVideoPlayExperienceState7, searchVideoPlayExperienceState8, searchVideoPlayExperienceState9, searchVideoPlayExperienceState10, searchVideoPlayExperienceState11, searchVideoPlayExperienceState12, searchVideoPlayExperienceState13, searchVideoPlayExperienceState14, searchVideoPlayExperienceState15, searchVideoPlayExperienceState16, searchVideoPlayExperienceState17, searchVideoPlayExperienceState18, searchVideoPlayExperienceState19, searchVideoPlayExperienceState20, searchVideoPlayExperienceState21};
        $VALUES = searchVideoPlayExperienceStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchVideoPlayExperienceStateArr);
    }

    public static SearchVideoPlayExperienceState valueOf(String str) {
        return (SearchVideoPlayExperienceState) Enum.valueOf(SearchVideoPlayExperienceState.class, str);
    }

    public SearchVideoPlayExperienceState(String str, int i) {
    }
}
