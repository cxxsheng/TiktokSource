package com.ss.android.ugc.aweme.homepage.land.router;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class HomePageTouteBundleKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HomePageTouteBundleKey[] $VALUES;
    public static final HomePageTouteBundleKey ActivityId;
    public static final HomePageTouteBundleKey TabId;
    public static final HomePageTouteBundleKey Url;

    public static EnumEntries<HomePageTouteBundleKey> getEntries() {
        return $ENTRIES;
    }

    public static HomePageTouteBundleKey[] values() {
        return (HomePageTouteBundleKey[]) $VALUES.clone();
    }

    static {
        HomePageTouteBundleKey homePageTouteBundleKey = new HomePageTouteBundleKey("TabId", 0);
        TabId = homePageTouteBundleKey;
        HomePageTouteBundleKey homePageTouteBundleKey2 = new HomePageTouteBundleKey("Url", 1);
        Url = homePageTouteBundleKey2;
        HomePageTouteBundleKey homePageTouteBundleKey3 = new HomePageTouteBundleKey("ActivityId", 2);
        ActivityId = homePageTouteBundleKey3;
        HomePageTouteBundleKey[] homePageTouteBundleKeyArr = {homePageTouteBundleKey, homePageTouteBundleKey2, homePageTouteBundleKey3};
        $VALUES = homePageTouteBundleKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(homePageTouteBundleKeyArr);
    }

    public static HomePageTouteBundleKey valueOf(String str) {
        return (HomePageTouteBundleKey) Enum.valueOf(HomePageTouteBundleKey.class, str);
    }

    public HomePageTouteBundleKey(String str, int i) {
    }
}
