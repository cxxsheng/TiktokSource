package com.ss.android.ugc.aweme.homepage.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class HomePageLeftEntranceList {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HomePageLeftEntranceList[] $VALUES;
    public static final HomePageLeftEntranceList HOMEPAGE_LEFT_AIRPLANE;
    public static final HomePageLeftEntranceList HOMEPAGE_LEFT_EMPTY;
    public static final HomePageLeftEntranceList HOMEPAGE_LEFT_EXTENSION_COMPONENT;
    public static final HomePageLeftEntranceList HOMEPAGE_LEFT_LOGIN;
    public static final HomePageLeftEntranceList HOMEPAGE_LEFT_SCAN;
    public static final HomePageLeftEntranceList HOMEPAGE_LEFT_SIDEBAR;
    public final String id;

    public static EnumEntries<HomePageLeftEntranceList> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static HomePageLeftEntranceList[] values() {
        return (HomePageLeftEntranceList[]) $VALUES.clone();
    }

    static {
        HomePageLeftEntranceList homePageLeftEntranceList = new HomePageLeftEntranceList("HOMEPAGE_LEFT_EMPTY", 0, "");
        HOMEPAGE_LEFT_EMPTY = homePageLeftEntranceList;
        HomePageLeftEntranceList homePageLeftEntranceList2 = new HomePageLeftEntranceList("HOMEPAGE_LEFT_SIDEBAR", 1, "homepage_left_sidebar");
        HOMEPAGE_LEFT_SIDEBAR = homePageLeftEntranceList2;
        HomePageLeftEntranceList homePageLeftEntranceList3 = new HomePageLeftEntranceList("HOMEPAGE_LEFT_SCAN", 2, "homepage_left_scan");
        HOMEPAGE_LEFT_SCAN = homePageLeftEntranceList3;
        HomePageLeftEntranceList homePageLeftEntranceList4 = new HomePageLeftEntranceList("HOMEPAGE_LEFT_EXTENSION_COMPONENT", 3, "homepage_left_extension_component");
        HOMEPAGE_LEFT_EXTENSION_COMPONENT = homePageLeftEntranceList4;
        HomePageLeftEntranceList homePageLeftEntranceList5 = new HomePageLeftEntranceList("HOMEPAGE_LEFT_LOGIN", 4, "homepage_left_login");
        HOMEPAGE_LEFT_LOGIN = homePageLeftEntranceList5;
        HomePageLeftEntranceList homePageLeftEntranceList6 = new HomePageLeftEntranceList("HOMEPAGE_LEFT_AIRPLANE", 5, "homepage_left_airplane");
        HOMEPAGE_LEFT_AIRPLANE = homePageLeftEntranceList6;
        HomePageLeftEntranceList[] homePageLeftEntranceListArr = {homePageLeftEntranceList, homePageLeftEntranceList2, homePageLeftEntranceList3, homePageLeftEntranceList4, homePageLeftEntranceList5, homePageLeftEntranceList6};
        $VALUES = homePageLeftEntranceListArr;
        $ENTRIES = EnumEntriesKt.enumEntries(homePageLeftEntranceListArr);
    }

    public static HomePageLeftEntranceList valueOf(String str) {
        return (HomePageLeftEntranceList) Enum.valueOf(HomePageLeftEntranceList.class, str);
    }

    public HomePageLeftEntranceList(String str, int i, String str2) {
        this.id = str2;
    }
}
