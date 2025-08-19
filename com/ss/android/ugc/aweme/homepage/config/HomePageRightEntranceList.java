package com.ss.android.ugc.aweme.homepage.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class HomePageRightEntranceList {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HomePageRightEntranceList[] $VALUES;
    public static final HomePageRightEntranceList HOMEPAGE_RIGHT_CAMERA;
    public static final HomePageRightEntranceList HOMEPAGE_RIGHT_LUCKY_BAG;
    public static final HomePageRightEntranceList HOMEPAGE_RIGHT_MALL;
    public static final HomePageRightEntranceList HOMEPAGE_RIGHT_SEARCH;
    public final String id;

    public static EnumEntries<HomePageRightEntranceList> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static HomePageRightEntranceList[] values() {
        return (HomePageRightEntranceList[]) $VALUES.clone();
    }

    static {
        HomePageRightEntranceList homePageRightEntranceList = new HomePageRightEntranceList("HOMEPAGE_RIGHT_SEARCH", 0, "homepage_right_search");
        HOMEPAGE_RIGHT_SEARCH = homePageRightEntranceList;
        HomePageRightEntranceList homePageRightEntranceList2 = new HomePageRightEntranceList("HOMEPAGE_RIGHT_CAMERA", 1, "homepage_camera");
        HOMEPAGE_RIGHT_CAMERA = homePageRightEntranceList2;
        HomePageRightEntranceList homePageRightEntranceList3 = new HomePageRightEntranceList("HOMEPAGE_RIGHT_MALL", 2, "homepage_right_mall");
        HOMEPAGE_RIGHT_MALL = homePageRightEntranceList3;
        HomePageRightEntranceList homePageRightEntranceList4 = new HomePageRightEntranceList("HOMEPAGE_RIGHT_LUCKY_BAG", 3, "homepage_lucky_bag");
        HOMEPAGE_RIGHT_LUCKY_BAG = homePageRightEntranceList4;
        HomePageRightEntranceList[] homePageRightEntranceListArr = {homePageRightEntranceList, homePageRightEntranceList2, homePageRightEntranceList3, homePageRightEntranceList4};
        $VALUES = homePageRightEntranceListArr;
        $ENTRIES = EnumEntriesKt.enumEntries(homePageRightEntranceListArr);
    }

    public static HomePageRightEntranceList valueOf(String str) {
        return (HomePageRightEntranceList) Enum.valueOf(HomePageRightEntranceList.class, str);
    }

    public HomePageRightEntranceList(String str, int i, String str2) {
        this.id = str2;
    }
}
