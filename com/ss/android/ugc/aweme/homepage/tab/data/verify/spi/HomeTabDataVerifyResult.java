package com.ss.android.ugc.aweme.homepage.tab.data.verify.spi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class HomeTabDataVerifyResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HomeTabDataVerifyResult[] $VALUES;
    public static final HomeTabDataVerifyResult ACCOUNT_CHANGED;
    public static final HomeTabDataVerifyResult BOTTOM_2_REPLACEABLE_TABS_DUPLICATE;
    public static final HomeTabDataVerifyResult BOTTOM_2_REPLACEABLE_TABS_EMPTY;
    public static final HomeTabDataVerifyResult BOTTOM_2_REPLACEABLE_TABS_IN_BOTTOM_TAB_NOT_2_TAB;
    public static final HomeTabDataVerifyResult BOTTOM_2_REPLACEABLE_TABS_LANDING_OR_MAIN_TAB;
    public static final HomeTabDataVerifyResult BOTTOM_2_REPLACEABLE_TABS_LESS_THAN_2;
    public static final HomeTabDataVerifyResult BOTTOM_2_REPLACEABLE_TABS_NOT_EXIST;
    public static final HomeTabDataVerifyResult BOTTOM_2_REPLACEABLE_TABS_NOT_SUPPORT;
    public static final HomeTabDataVerifyResult BOTTOM_2_REPLACEABLE_TABS_NO_BOTTOM_2_TAB;
    public static final HomeTabDataVerifyResult BOTTOM_2_REPLACEABLE_TABS_TAB_NOT_DELETABLE;
    public static final HomeTabDataVerifyResult BOTTOM_2_REPLACEABLE_TABS_TAB_NOT_DRAGGABLE;
    public static final HomeTabDataVerifyResult BOTTOM_TAB_ICON_INCONSISTENCY;
    public static final HomeTabDataVerifyResult BOTTOM_TAB_ICON_INVALID;
    public static final HomeTabDataVerifyResult BOTTOM_TAB_LIVE_DOUBLE_CLIENT_OPEN;
    public static final HomeTabDataVerifyResult BOTTOM_TAB_LIVE_DOUBLE_INDEX_ERROR;
    public static final HomeTabDataVerifyResult BOTTOM_TAB_LIVE_DOUBLE_SERVER_OPEN;
    public static final HomeTabDataVerifyResult BOTTOM_TAB_SIZE_INVALID;
    public static final HomeTabDataVerifyResult EMPTY_ENTER_FROM;
    public static final HomeTabDataVerifyResult EMPTY_ITEM;
    public static final HomeTabDataVerifyResult EMPTY_TAB_ID;
    public static final HomeTabDataVerifyResult EMPTY_TAB_TITLE;
    public static final HomeTabDataVerifyResult ERROR;
    public static final HomeTabDataVerifyResult FIXED_TAB_NOT_SHOW;
    public static final HomeTabDataVerifyResult HAS_DUPLICATE_TAB;
    public static final HomeTabDataVerifyResult INVALID_BOTTOM_TAB;
    public static final HomeTabDataVerifyResult INVALID_TOP_TAB;
    public static final HomeTabDataVerifyResult INVALID_XTAB_ID;
    public static final HomeTabDataVerifyResult MAIN_TAB_NOT_SHOW;
    public static final HomeTabDataVerifyResult NO_FIXED_TAB;
    public static final HomeTabDataVerifyResult NO_FIXED_TAB_MOVABLE;
    public static final HomeTabDataVerifyResult NO_HOME_CONTAINS_LAND_TAB;
    public static final HomeTabDataVerifyResult NO_HOME_CONTAINS_MAIN_TAB;
    public static final HomeTabDataVerifyResult NO_HOME_LAND_TAB;
    public static final HomeTabDataVerifyResult NO_HOME_MAIN_TAB;
    public static final HomeTabDataVerifyResult NO_HOME_TAB;
    public static final HomeTabDataVerifyResult NO_RECOMMEND_TAB;
    public static final HomeTabDataVerifyResult NO_XTAB_SUB_TABS;
    public static final HomeTabDataVerifyResult RECOMMEND_SORT_LIST_INDEX_ERROR;
    public static final HomeTabDataVerifyResult RECOMMEND_SORT_LIST_SIZE_ERROR;
    public static final HomeTabDataVerifyResult RECOMMEND_SORT_LIST_TAB_ID_EMPTY_ERROR;
    public static final HomeTabDataVerifyResult RECOMMEND_SORT_LIST_TAB_ID_ERROR;
    public static final HomeTabDataVerifyResult RECOMMEND_SORT_LIST_TAB_ID_REPEAT_ERROR;
    public static final HomeTabDataVerifyResult RECOMMEND_TAB_DELETABLE;
    public static final HomeTabDataVerifyResult RECOMMEND_TAB_MOVEABLE;
    public static final HomeTabDataVerifyResult RECOMMEND_TAB_UNSHOW;
    public static final HomeTabDataVerifyResult SUB_TAB_LIST_EMPTY;
    public static final HomeTabDataVerifyResult SUCCESS;
    public static final HomeTabDataVerifyResult TAB_DRAG_TYPE_INVALID;
    public static final HomeTabDataVerifyResult TAB_LIST_EMPTY;
    public static final HomeTabDataVerifyResult TOP_TAB_EMPTY;
    public final int code;
    public String message;

    public static EnumEntries<HomeTabDataVerifyResult> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public static HomeTabDataVerifyResult[] values() {
        return (HomeTabDataVerifyResult[]) $VALUES.clone();
    }

    static {
        HomeTabDataVerifyResult homeTabDataVerifyResult = new HomeTabDataVerifyResult("SUCCESS", 0, 1000, "");
        SUCCESS = homeTabDataVerifyResult;
        HomeTabDataVerifyResult homeTabDataVerifyResult2 = new HomeTabDataVerifyResult("ERROR", 1, -1, "unknown error");
        ERROR = homeTabDataVerifyResult2;
        HomeTabDataVerifyResult homeTabDataVerifyResult3 = new HomeTabDataVerifyResult("BOTTOM_2_REPLACEABLE_TABS_EMPTY", 2, 201, "bottom 2 replaceable tabs empty");
        BOTTOM_2_REPLACEABLE_TABS_EMPTY = homeTabDataVerifyResult3;
        HomeTabDataVerifyResult homeTabDataVerifyResult4 = new HomeTabDataVerifyResult("BOTTOM_2_REPLACEABLE_TABS_LESS_THAN_2", 3, 202, "bottom 2 replaceable tabs less than 2");
        BOTTOM_2_REPLACEABLE_TABS_LESS_THAN_2 = homeTabDataVerifyResult4;
        HomeTabDataVerifyResult homeTabDataVerifyResult5 = new HomeTabDataVerifyResult("BOTTOM_2_REPLACEABLE_TABS_DUPLICATE", 4, 203, "bottom 2 replaceable tabs duplicate");
        BOTTOM_2_REPLACEABLE_TABS_DUPLICATE = homeTabDataVerifyResult5;
        HomeTabDataVerifyResult homeTabDataVerifyResult6 = new HomeTabDataVerifyResult("BOTTOM_2_REPLACEABLE_TABS_NOT_SUPPORT", 5, 204, "bottom 2 replaceable tabs not support bottom");
        BOTTOM_2_REPLACEABLE_TABS_NOT_SUPPORT = homeTabDataVerifyResult6;
        HomeTabDataVerifyResult homeTabDataVerifyResult7 = new HomeTabDataVerifyResult("BOTTOM_2_REPLACEABLE_TABS_NOT_EXIST", 6, 205, "bottom 2 replaceable tabs not exist");
        BOTTOM_2_REPLACEABLE_TABS_NOT_EXIST = homeTabDataVerifyResult7;
        HomeTabDataVerifyResult homeTabDataVerifyResult8 = new HomeTabDataVerifyResult("BOTTOM_2_REPLACEABLE_TABS_NO_BOTTOM_2_TAB", 7, 206, "bottom 2 replaceable tabs no bottom 2 tab");
        BOTTOM_2_REPLACEABLE_TABS_NO_BOTTOM_2_TAB = homeTabDataVerifyResult8;
        HomeTabDataVerifyResult homeTabDataVerifyResult9 = new HomeTabDataVerifyResult("BOTTOM_2_REPLACEABLE_TABS_IN_BOTTOM_TAB_NOT_2_TAB", 8, 207, "bottom 2 replaceable tabs in bottom not 2");
        BOTTOM_2_REPLACEABLE_TABS_IN_BOTTOM_TAB_NOT_2_TAB = homeTabDataVerifyResult9;
        HomeTabDataVerifyResult homeTabDataVerifyResult10 = new HomeTabDataVerifyResult("BOTTOM_2_REPLACEABLE_TABS_TAB_NOT_DELETABLE", 9, 208, "bottom 2 replaceable tabs not deletable");
        BOTTOM_2_REPLACEABLE_TABS_TAB_NOT_DELETABLE = homeTabDataVerifyResult10;
        HomeTabDataVerifyResult homeTabDataVerifyResult11 = new HomeTabDataVerifyResult("BOTTOM_2_REPLACEABLE_TABS_TAB_NOT_DRAGGABLE", 10, 209, "bottom 2 replaceable tabs not draggable");
        BOTTOM_2_REPLACEABLE_TABS_TAB_NOT_DRAGGABLE = homeTabDataVerifyResult11;
        HomeTabDataVerifyResult homeTabDataVerifyResult12 = new HomeTabDataVerifyResult("BOTTOM_2_REPLACEABLE_TABS_LANDING_OR_MAIN_TAB", 11, 210, "bottom 2 replaceable tabs landing or main tab");
        BOTTOM_2_REPLACEABLE_TABS_LANDING_OR_MAIN_TAB = homeTabDataVerifyResult12;
        HomeTabDataVerifyResult homeTabDataVerifyResult13 = new HomeTabDataVerifyResult("BOTTOM_TAB_SIZE_INVALID", 12, 1001, "bottom list size < 5");
        BOTTOM_TAB_SIZE_INVALID = homeTabDataVerifyResult13;
        HomeTabDataVerifyResult homeTabDataVerifyResult14 = new HomeTabDataVerifyResult("NO_HOME_TAB", 13, 1002, "no homepage_home tab");
        NO_HOME_TAB = homeTabDataVerifyResult14;
        HomeTabDataVerifyResult homeTabDataVerifyResult15 = new HomeTabDataVerifyResult("NO_RECOMMEND_TAB", 14, 1003, "no homepage_hot tab");
        NO_RECOMMEND_TAB = homeTabDataVerifyResult15;
        HomeTabDataVerifyResult homeTabDataVerifyResult16 = new HomeTabDataVerifyResult("TAB_LIST_EMPTY", 15, 1004, "tab list empty");
        TAB_LIST_EMPTY = homeTabDataVerifyResult16;
        HomeTabDataVerifyResult homeTabDataVerifyResult17 = new HomeTabDataVerifyResult("EMPTY_TAB_TITLE", 16, 1005, "empty tab title");
        EMPTY_TAB_TITLE = homeTabDataVerifyResult17;
        HomeTabDataVerifyResult homeTabDataVerifyResult18 = new HomeTabDataVerifyResult("EMPTY_ENTER_FROM", 17, 1006, "empty enter from");
        EMPTY_ENTER_FROM = homeTabDataVerifyResult18;
        HomeTabDataVerifyResult homeTabDataVerifyResult19 = new HomeTabDataVerifyResult("INVALID_BOTTOM_TAB", 18, 1007, "invalid bottom tab");
        INVALID_BOTTOM_TAB = homeTabDataVerifyResult19;
        HomeTabDataVerifyResult homeTabDataVerifyResult20 = new HomeTabDataVerifyResult("TOP_TAB_EMPTY", 19, 1008, "top tab empty");
        TOP_TAB_EMPTY = homeTabDataVerifyResult20;
        HomeTabDataVerifyResult homeTabDataVerifyResult21 = new HomeTabDataVerifyResult("INVALID_TOP_TAB", 20, 1009, "invalid top tab");
        INVALID_TOP_TAB = homeTabDataVerifyResult21;
        HomeTabDataVerifyResult homeTabDataVerifyResult22 = new HomeTabDataVerifyResult("NO_XTAB_SUB_TABS", 21, 1010, "has homepage_xtab, but has't sub tab");
        NO_XTAB_SUB_TABS = homeTabDataVerifyResult22;
        HomeTabDataVerifyResult homeTabDataVerifyResult23 = new HomeTabDataVerifyResult("INVALID_XTAB_ID", 22, 1011, "invalid xtab id");
        INVALID_XTAB_ID = homeTabDataVerifyResult23;
        HomeTabDataVerifyResult homeTabDataVerifyResult24 = new HomeTabDataVerifyResult("HAS_DUPLICATE_TAB", 23, 1012, "has duplicate tab");
        HAS_DUPLICATE_TAB = homeTabDataVerifyResult24;
        HomeTabDataVerifyResult homeTabDataVerifyResult25 = new HomeTabDataVerifyResult("RECOMMEND_TAB_DELETABLE", 24, 1013, "homepage_hot tab deletable");
        RECOMMEND_TAB_DELETABLE = homeTabDataVerifyResult25;
        HomeTabDataVerifyResult homeTabDataVerifyResult26 = new HomeTabDataVerifyResult("RECOMMEND_TAB_UNSHOW", 25, 1014, "homepage_hot tab unshow");
        RECOMMEND_TAB_UNSHOW = homeTabDataVerifyResult26;
        HomeTabDataVerifyResult homeTabDataVerifyResult27 = new HomeTabDataVerifyResult("EMPTY_ITEM", 26, 1015, "empty tab item");
        EMPTY_ITEM = homeTabDataVerifyResult27;
        HomeTabDataVerifyResult homeTabDataVerifyResult28 = new HomeTabDataVerifyResult("EMPTY_TAB_ID", 27, 1016, "empty tab id");
        EMPTY_TAB_ID = homeTabDataVerifyResult28;
        HomeTabDataVerifyResult homeTabDataVerifyResult29 = new HomeTabDataVerifyResult("RECOMMEND_TAB_MOVEABLE", 28, 1017, "homepage_hot tab moveable");
        RECOMMEND_TAB_MOVEABLE = homeTabDataVerifyResult29;
        HomeTabDataVerifyResult homeTabDataVerifyResult30 = new HomeTabDataVerifyResult("TAB_DRAG_TYPE_INVALID", 29, 1018, "tab drag type invalid");
        TAB_DRAG_TYPE_INVALID = homeTabDataVerifyResult30;
        HomeTabDataVerifyResult homeTabDataVerifyResult31 = new HomeTabDataVerifyResult("ACCOUNT_CHANGED", 30, 1019, "account change.");
        ACCOUNT_CHANGED = homeTabDataVerifyResult31;
        HomeTabDataVerifyResult homeTabDataVerifyResult32 = new HomeTabDataVerifyResult("SUB_TAB_LIST_EMPTY", 31, 1020, "sub tab list empty");
        SUB_TAB_LIST_EMPTY = homeTabDataVerifyResult32;
        HomeTabDataVerifyResult homeTabDataVerifyResult33 = new HomeTabDataVerifyResult("RECOMMEND_SORT_LIST_SIZE_ERROR", 32, 1021, "recommend sort list size error");
        RECOMMEND_SORT_LIST_SIZE_ERROR = homeTabDataVerifyResult33;
        HomeTabDataVerifyResult homeTabDataVerifyResult34 = new HomeTabDataVerifyResult("RECOMMEND_SORT_LIST_INDEX_ERROR", 33, 1022, "recommend sort list index error");
        RECOMMEND_SORT_LIST_INDEX_ERROR = homeTabDataVerifyResult34;
        HomeTabDataVerifyResult homeTabDataVerifyResult35 = new HomeTabDataVerifyResult("RECOMMEND_SORT_LIST_TAB_ID_ERROR", 34, 1023, "recommend sort list tab id error");
        RECOMMEND_SORT_LIST_TAB_ID_ERROR = homeTabDataVerifyResult35;
        HomeTabDataVerifyResult homeTabDataVerifyResult36 = new HomeTabDataVerifyResult("RECOMMEND_SORT_LIST_TAB_ID_REPEAT_ERROR", 35, 1024, "recommend sort list tab id repeat");
        RECOMMEND_SORT_LIST_TAB_ID_REPEAT_ERROR = homeTabDataVerifyResult36;
        HomeTabDataVerifyResult homeTabDataVerifyResult37 = new HomeTabDataVerifyResult("RECOMMEND_SORT_LIST_TAB_ID_EMPTY_ERROR", 36, 1025, "recommend sort list tab id empty");
        RECOMMEND_SORT_LIST_TAB_ID_EMPTY_ERROR = homeTabDataVerifyResult37;
        HomeTabDataVerifyResult homeTabDataVerifyResult38 = new HomeTabDataVerifyResult("NO_HOME_MAIN_TAB", 37, 1026, "no main_tab");
        NO_HOME_MAIN_TAB = homeTabDataVerifyResult38;
        HomeTabDataVerifyResult homeTabDataVerifyResult39 = new HomeTabDataVerifyResult("NO_HOME_LAND_TAB", 38, 1027, "no land_tab");
        NO_HOME_LAND_TAB = homeTabDataVerifyResult39;
        HomeTabDataVerifyResult homeTabDataVerifyResult40 = new HomeTabDataVerifyResult("NO_HOME_CONTAINS_MAIN_TAB", 39, 1028, "no contains main_tab");
        NO_HOME_CONTAINS_MAIN_TAB = homeTabDataVerifyResult40;
        HomeTabDataVerifyResult homeTabDataVerifyResult41 = new HomeTabDataVerifyResult("NO_HOME_CONTAINS_LAND_TAB", 40, 1029, "no contains land_tab");
        NO_HOME_CONTAINS_LAND_TAB = homeTabDataVerifyResult41;
        HomeTabDataVerifyResult homeTabDataVerifyResult42 = new HomeTabDataVerifyResult("MAIN_TAB_NOT_SHOW", 41, 1030, "main_tab not show");
        MAIN_TAB_NOT_SHOW = homeTabDataVerifyResult42;
        HomeTabDataVerifyResult homeTabDataVerifyResult43 = new HomeTabDataVerifyResult("NO_FIXED_TAB", 42, 1031, "no fixed tab");
        NO_FIXED_TAB = homeTabDataVerifyResult43;
        HomeTabDataVerifyResult homeTabDataVerifyResult44 = new HomeTabDataVerifyResult("NO_FIXED_TAB_MOVABLE", 43, 1032, "fixed tab movable");
        NO_FIXED_TAB_MOVABLE = homeTabDataVerifyResult44;
        HomeTabDataVerifyResult homeTabDataVerifyResult45 = new HomeTabDataVerifyResult("FIXED_TAB_NOT_SHOW", 44, 1033, "fixed tab not show");
        FIXED_TAB_NOT_SHOW = homeTabDataVerifyResult45;
        HomeTabDataVerifyResult homeTabDataVerifyResult46 = new HomeTabDataVerifyResult("BOTTOM_TAB_ICON_INCONSISTENCY", 45, 1034, "bottom tab icon inconsistency");
        BOTTOM_TAB_ICON_INCONSISTENCY = homeTabDataVerifyResult46;
        HomeTabDataVerifyResult homeTabDataVerifyResult47 = new HomeTabDataVerifyResult("BOTTOM_TAB_ICON_INVALID", 46, 1034, "bottom tab icon invalid");
        BOTTOM_TAB_ICON_INVALID = homeTabDataVerifyResult47;
        HomeTabDataVerifyResult homeTabDataVerifyResult48 = new HomeTabDataVerifyResult("BOTTOM_TAB_LIVE_DOUBLE_CLIENT_OPEN", 47, 1035, "live double tab client open server close");
        BOTTOM_TAB_LIVE_DOUBLE_CLIENT_OPEN = homeTabDataVerifyResult48;
        HomeTabDataVerifyResult homeTabDataVerifyResult49 = new HomeTabDataVerifyResult("BOTTOM_TAB_LIVE_DOUBLE_SERVER_OPEN", 48, 1036, "live double tab client close server open");
        BOTTOM_TAB_LIVE_DOUBLE_SERVER_OPEN = homeTabDataVerifyResult49;
        HomeTabDataVerifyResult homeTabDataVerifyResult50 = new HomeTabDataVerifyResult("BOTTOM_TAB_LIVE_DOUBLE_INDEX_ERROR", 49, 1037, "live double tab index error");
        BOTTOM_TAB_LIVE_DOUBLE_INDEX_ERROR = homeTabDataVerifyResult50;
        HomeTabDataVerifyResult[] homeTabDataVerifyResultArr = {homeTabDataVerifyResult, homeTabDataVerifyResult2, homeTabDataVerifyResult3, homeTabDataVerifyResult4, homeTabDataVerifyResult5, homeTabDataVerifyResult6, homeTabDataVerifyResult7, homeTabDataVerifyResult8, homeTabDataVerifyResult9, homeTabDataVerifyResult10, homeTabDataVerifyResult11, homeTabDataVerifyResult12, homeTabDataVerifyResult13, homeTabDataVerifyResult14, homeTabDataVerifyResult15, homeTabDataVerifyResult16, homeTabDataVerifyResult17, homeTabDataVerifyResult18, homeTabDataVerifyResult19, homeTabDataVerifyResult20, homeTabDataVerifyResult21, homeTabDataVerifyResult22, homeTabDataVerifyResult23, homeTabDataVerifyResult24, homeTabDataVerifyResult25, homeTabDataVerifyResult26, homeTabDataVerifyResult27, homeTabDataVerifyResult28, homeTabDataVerifyResult29, homeTabDataVerifyResult30, homeTabDataVerifyResult31, homeTabDataVerifyResult32, homeTabDataVerifyResult33, homeTabDataVerifyResult34, homeTabDataVerifyResult35, homeTabDataVerifyResult36, homeTabDataVerifyResult37, homeTabDataVerifyResult38, homeTabDataVerifyResult39, homeTabDataVerifyResult40, homeTabDataVerifyResult41, homeTabDataVerifyResult42, homeTabDataVerifyResult43, homeTabDataVerifyResult44, homeTabDataVerifyResult45, homeTabDataVerifyResult46, homeTabDataVerifyResult47, homeTabDataVerifyResult48, homeTabDataVerifyResult49, homeTabDataVerifyResult50};
        $VALUES = homeTabDataVerifyResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(homeTabDataVerifyResultArr);
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public static HomeTabDataVerifyResult valueOf(String str) {
        return (HomeTabDataVerifyResult) Enum.valueOf(HomeTabDataVerifyResult.class, str);
    }

    public HomeTabDataVerifyResult(String str, int i, int i2, String str2) {
        this.code = i2;
        this.message = str2;
    }
}
