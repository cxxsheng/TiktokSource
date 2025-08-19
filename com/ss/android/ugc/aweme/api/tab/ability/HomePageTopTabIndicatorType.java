package com.ss.android.ugc.aweme.api.tab.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class HomePageTopTabIndicatorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HomePageTopTabIndicatorType[] $VALUES;
    public static final HomePageTopTabIndicatorType C2;
    public static final HomePageTopTabIndicatorType NORMAL;

    public static EnumEntries<HomePageTopTabIndicatorType> getEntries() {
        return $ENTRIES;
    }

    public static HomePageTopTabIndicatorType[] values() {
        return (HomePageTopTabIndicatorType[]) $VALUES.clone();
    }

    static {
        HomePageTopTabIndicatorType homePageTopTabIndicatorType = new HomePageTopTabIndicatorType("NORMAL", 0);
        NORMAL = homePageTopTabIndicatorType;
        HomePageTopTabIndicatorType homePageTopTabIndicatorType2 = new HomePageTopTabIndicatorType("C2", 1);
        C2 = homePageTopTabIndicatorType2;
        HomePageTopTabIndicatorType[] homePageTopTabIndicatorTypeArr = {homePageTopTabIndicatorType, homePageTopTabIndicatorType2};
        $VALUES = homePageTopTabIndicatorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(homePageTopTabIndicatorTypeArr);
    }

    public static HomePageTopTabIndicatorType valueOf(String str) {
        return (HomePageTopTabIndicatorType) Enum.valueOf(HomePageTopTabIndicatorType.class, str);
    }

    public HomePageTopTabIndicatorType(String str, int i) {
    }
}
