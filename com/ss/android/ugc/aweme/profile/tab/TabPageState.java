package com.ss.android.ugc.aweme.profile.tab;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class TabPageState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabPageState[] $VALUES;
    public static final TabPageState CLEAR_DATA;
    public static final TabPageState CLEAR_DATA_BEFORE_SUPER;
    public static final TabPageState EXIT_FROM_POST_DETAIL;
    public static final TabPageState FOLLOW_STATUS_CHANGE;

    @Deprecated(message = "作品、喜欢Tab不再分发此事件")
    public static final TabPageState HANDLE_HAS_MORE;
    public static final TabPageState HIDDEN_CHANGED;
    public static final TabPageState LOAD_FULL_USER;
    public static final TabPageState ON_CONFIGURATION_CHANGED;
    public static final TabPageState ON_CREATE;
    public static final TabPageState ON_CREATE_VIEW;
    public static final TabPageState ON_DESTROY;
    public static final TabPageState ON_DESTROY_VIEW;
    public static final TabPageState ON_DESTROY_VIEW_BEFORE_SUPER;
    public static final TabPageState ON_FORWARD_LOAD_MORE_RESULT;
    public static final TabPageState ON_LIST_LAYOUT_COMPLETED;

    @Deprecated(message = "作品、喜欢Tab不再分发此事件")
    public static final TabPageState ON_LOAD_MORE_RESULT;
    public static final TabPageState ON_LOAD_MORE_TO_AWEME_RESULT;
    public static final TabPageState ON_LOAD_MORE_TO_TIMELINE_RESULT;
    public static final TabPageState ON_PAGE_SWIPE_START;
    public static final TabPageState ON_PARENT_DESTROY_VIEW;
    public static final TabPageState ON_PARENT_STOP;
    public static final TabPageState ON_PAUSE;

    @Deprecated(message = "作品、喜欢Tab不再分发此事件")
    public static final TabPageState ON_RECYCLERVIEW_LAYOUT_COMPLETED;

    @Deprecated(message = "作品、喜欢Tab不再分发此事件")
    public static final TabPageState ON_REFRESH_RESULT;
    public static final TabPageState ON_RESUME;
    public static final TabPageState ON_SHOW_LOAD_EMPTY;

    @Deprecated(message = "作品、喜欢Tab不再分发此事件")
    public static final TabPageState ON_SHOW_LOAD_ERROR;

    @Deprecated(message = "作品、喜欢Tab不再分发此事件")
    public static final TabPageState ON_SHOW_LOAD_MORE_ERROR;
    public static final TabPageState ON_START;
    public static final TabPageState ON_STOP;
    public static final TabPageState ON_SUB_TAB_VISIBLE_CHANGE;

    @Deprecated(message = "作品、喜欢Tab不再分发此事件")
    public static final TabPageState ON_VIEW_ATTACHED_TO_WINDOW;
    public static final TabPageState ON_VIEW_CREATED;
    public static final TabPageState ON_VISIBLE_CHANGE;
    public static final TabPageState PAGE_CHANGED;

    @Deprecated(message = "作品、喜欢Tab不再分发此事件")
    public static final TabPageState SHOW_LOAD_MORE_LOADING;
    public static final TabPageState USER_VISIBLE_HINT;

    public static EnumEntries<TabPageState> getEntries() {
        return $ENTRIES;
    }

    public static TabPageState[] values() {
        return (TabPageState[]) $VALUES.clone();
    }

    static {
        TabPageState tabPageState = new TabPageState("ON_CREATE", 0);
        ON_CREATE = tabPageState;
        TabPageState tabPageState2 = new TabPageState("ON_START", 1);
        ON_START = tabPageState2;
        TabPageState tabPageState3 = new TabPageState("ON_CREATE_VIEW", 2);
        ON_CREATE_VIEW = tabPageState3;
        TabPageState tabPageState4 = new TabPageState("ON_VIEW_CREATED", 3);
        ON_VIEW_CREATED = tabPageState4;
        TabPageState tabPageState5 = new TabPageState("ON_DESTROY", 4);
        ON_DESTROY = tabPageState5;
        TabPageState tabPageState6 = new TabPageState("ON_PAUSE", 5);
        ON_PAUSE = tabPageState6;
        TabPageState tabPageState7 = new TabPageState("ON_STOP", 6);
        ON_STOP = tabPageState7;
        TabPageState tabPageState8 = new TabPageState("ON_RESUME", 7);
        ON_RESUME = tabPageState8;
        TabPageState tabPageState9 = new TabPageState("USER_VISIBLE_HINT", 8);
        USER_VISIBLE_HINT = tabPageState9;
        TabPageState tabPageState10 = new TabPageState("HIDDEN_CHANGED", 9);
        HIDDEN_CHANGED = tabPageState10;
        TabPageState tabPageState11 = new TabPageState("ON_DESTROY_VIEW_BEFORE_SUPER", 10);
        ON_DESTROY_VIEW_BEFORE_SUPER = tabPageState11;
        TabPageState tabPageState12 = new TabPageState("ON_DESTROY_VIEW", 11);
        ON_DESTROY_VIEW = tabPageState12;
        TabPageState tabPageState13 = new TabPageState("FOLLOW_STATUS_CHANGE", 12);
        FOLLOW_STATUS_CHANGE = tabPageState13;
        TabPageState tabPageState14 = new TabPageState("PAGE_CHANGED", 13);
        PAGE_CHANGED = tabPageState14;
        TabPageState tabPageState15 = new TabPageState("ON_REFRESH_RESULT", 14);
        ON_REFRESH_RESULT = tabPageState15;
        TabPageState tabPageState16 = new TabPageState("ON_LOAD_MORE_RESULT", 15);
        ON_LOAD_MORE_RESULT = tabPageState16;
        TabPageState tabPageState17 = new TabPageState("ON_SHOW_LOAD_MORE_ERROR", 16);
        ON_SHOW_LOAD_MORE_ERROR = tabPageState17;
        TabPageState tabPageState18 = new TabPageState("ON_FORWARD_LOAD_MORE_RESULT", 17);
        ON_FORWARD_LOAD_MORE_RESULT = tabPageState18;
        TabPageState tabPageState19 = new TabPageState("ON_LOAD_MORE_TO_TIMELINE_RESULT", 18);
        ON_LOAD_MORE_TO_TIMELINE_RESULT = tabPageState19;
        TabPageState tabPageState20 = new TabPageState("ON_LOAD_MORE_TO_AWEME_RESULT", 19);
        ON_LOAD_MORE_TO_AWEME_RESULT = tabPageState20;
        TabPageState tabPageState21 = new TabPageState("ON_SHOW_LOAD_ERROR", 20);
        ON_SHOW_LOAD_ERROR = tabPageState21;
        TabPageState tabPageState22 = new TabPageState("ON_SHOW_LOAD_EMPTY", 21);
        ON_SHOW_LOAD_EMPTY = tabPageState22;
        TabPageState tabPageState23 = new TabPageState("LOAD_FULL_USER", 22);
        LOAD_FULL_USER = tabPageState23;
        TabPageState tabPageState24 = new TabPageState("CLEAR_DATA", 23);
        CLEAR_DATA = tabPageState24;
        TabPageState tabPageState25 = new TabPageState("CLEAR_DATA_BEFORE_SUPER", 24);
        CLEAR_DATA_BEFORE_SUPER = tabPageState25;
        TabPageState tabPageState26 = new TabPageState("ON_LIST_LAYOUT_COMPLETED", 25);
        ON_LIST_LAYOUT_COMPLETED = tabPageState26;
        TabPageState tabPageState27 = new TabPageState("ON_VISIBLE_CHANGE", 26);
        ON_VISIBLE_CHANGE = tabPageState27;
        TabPageState tabPageState28 = new TabPageState("EXIT_FROM_POST_DETAIL", 27);
        EXIT_FROM_POST_DETAIL = tabPageState28;
        TabPageState tabPageState29 = new TabPageState("HANDLE_HAS_MORE", 28);
        HANDLE_HAS_MORE = tabPageState29;
        TabPageState tabPageState30 = new TabPageState("SHOW_LOAD_MORE_LOADING", 29);
        SHOW_LOAD_MORE_LOADING = tabPageState30;
        TabPageState tabPageState31 = new TabPageState("ON_VIEW_ATTACHED_TO_WINDOW", 30);
        ON_VIEW_ATTACHED_TO_WINDOW = tabPageState31;
        TabPageState tabPageState32 = new TabPageState("ON_RECYCLERVIEW_LAYOUT_COMPLETED", 31);
        ON_RECYCLERVIEW_LAYOUT_COMPLETED = tabPageState32;
        TabPageState tabPageState33 = new TabPageState("ON_SUB_TAB_VISIBLE_CHANGE", 32);
        ON_SUB_TAB_VISIBLE_CHANGE = tabPageState33;
        TabPageState tabPageState34 = new TabPageState("ON_CONFIGURATION_CHANGED", 33);
        ON_CONFIGURATION_CHANGED = tabPageState34;
        TabPageState tabPageState35 = new TabPageState("ON_PAGE_SWIPE_START", 34);
        ON_PAGE_SWIPE_START = tabPageState35;
        TabPageState tabPageState36 = new TabPageState("ON_PARENT_DESTROY_VIEW", 35);
        ON_PARENT_DESTROY_VIEW = tabPageState36;
        TabPageState tabPageState37 = new TabPageState("ON_PARENT_STOP", 36);
        ON_PARENT_STOP = tabPageState37;
        TabPageState[] tabPageStateArr = {tabPageState, tabPageState2, tabPageState3, tabPageState4, tabPageState5, tabPageState6, tabPageState7, tabPageState8, tabPageState9, tabPageState10, tabPageState11, tabPageState12, tabPageState13, tabPageState14, tabPageState15, tabPageState16, tabPageState17, tabPageState18, tabPageState19, tabPageState20, tabPageState21, tabPageState22, tabPageState23, tabPageState24, tabPageState25, tabPageState26, tabPageState27, tabPageState28, tabPageState29, tabPageState30, tabPageState31, tabPageState32, tabPageState33, tabPageState34, tabPageState35, tabPageState36, tabPageState37};
        $VALUES = tabPageStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabPageStateArr);
    }

    public static TabPageState valueOf(String str) {
        return (TabPageState) Enum.valueOf(TabPageState.class, str);
    }

    public TabPageState(String str, int i) {
    }
}
