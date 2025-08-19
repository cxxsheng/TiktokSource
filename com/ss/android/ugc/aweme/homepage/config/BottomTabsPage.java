package com.ss.android.ugc.aweme.homepage.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class BottomTabsPage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BottomTabsPage[] $VALUES;
    public static final BottomTabsPage HOMEPAGE_AI_SEARCH;
    public static final BottomTabsPage HOMEPAGE_DUOSHAN_DISCOVERY;
    public static final BottomTabsPage HOMEPAGE_FAMILIAR;
    public static final BottomTabsPage HOMEPAGE_FOLLOW;
    public static final BottomTabsPage HOMEPAGE_HOME;
    public static final BottomTabsPage HOMEPAGE_HUBBLE;
    public static final BottomTabsPage HOMEPAGE_LUCKY_BAG;
    public static final BottomTabsPage HOMEPAGE_MALL;
    public static final BottomTabsPage HOMEPAGE_NEARBY;
    public static final BottomTabsPage HOMEPAGE_NOTIFICATION;
    public static final BottomTabsPage HOMEPAGE_PROFILE;
    public static final BottomTabsPage HOMEPAGE_PUBLISH;
    public static final BottomTabsPage HOMEPAGE_THEATER;
    public final String id;
    public final String tabName;
    public final String tetrisTabName;
    public final String title;

    public static EnumEntries<BottomTabsPage> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final String getTetrisTabName() {
        return this.tetrisTabName;
    }

    public final String getTitle() {
        return this.title;
    }

    public static BottomTabsPage[] values() {
        return (BottomTabsPage[]) $VALUES.clone();
    }

    static {
        BottomTabsPage bottomTabsPage = new BottomTabsPage("HOMEPAGE_HOME", 0, "homepage_home", "首页", "HOME", "HOME");
        HOMEPAGE_HOME = bottomTabsPage;
        BottomTabsPage bottomTabsPage2 = new BottomTabsPage("HOMEPAGE_FOLLOW", 1, "homepage_follow", "关注", "FOLLOW", "FOLLOW");
        HOMEPAGE_FOLLOW = bottomTabsPage2;
        BottomTabsPage bottomTabsPage3 = new BottomTabsPage("HOMEPAGE_NEARBY", 2, "homepage_nearby", "同城", "NEARBY", "NEARBY");
        HOMEPAGE_NEARBY = bottomTabsPage3;
        BottomTabsPage bottomTabsPage4 = new BottomTabsPage("HOMEPAGE_FAMILIAR", 3, "homepage_familiar", "朋友", "FAMILIAR", "FAMILIAR");
        HOMEPAGE_FAMILIAR = bottomTabsPage4;
        BottomTabsPage bottomTabsPage5 = new BottomTabsPage("HOMEPAGE_NOTIFICATION", 4, "homepage_notification", "消息", "NOTIFICATION", "NOTIFICATION");
        HOMEPAGE_NOTIFICATION = bottomTabsPage5;
        BottomTabsPage bottomTabsPage6 = new BottomTabsPage("HOMEPAGE_PROFILE", 5, "homepage_profile", "我", "USER", "USER");
        HOMEPAGE_PROFILE = bottomTabsPage6;
        BottomTabsPage bottomTabsPage7 = new BottomTabsPage("HOMEPAGE_LUCKY_BAG", 6, "homepage_lucky_bag", "福袋", "LUCKY_BAG", "LUCKY_BAG");
        HOMEPAGE_LUCKY_BAG = bottomTabsPage7;
        BottomTabsPage bottomTabsPage8 = new BottomTabsPage("HOMEPAGE_PUBLISH", 7, "homepage_publish", "发布", "PUBLISH", "");
        HOMEPAGE_PUBLISH = bottomTabsPage8;
        BottomTabsPage bottomTabsPage9 = new BottomTabsPage("HOMEPAGE_MALL", 8, "homepage_mall", "商城", "MALL", "MALL");
        HOMEPAGE_MALL = bottomTabsPage9;
        BottomTabsPage bottomTabsPage10 = new BottomTabsPage("HOMEPAGE_THEATER", 9, "homepage_theater", "放映厅", "THEATER", "THEATER");
        HOMEPAGE_THEATER = bottomTabsPage10;
        BottomTabsPage bottomTabsPage11 = new BottomTabsPage("HOMEPAGE_HUBBLE", 10, "homepage_search_home", "首页", "HUBBLE", "HUBBLE");
        HOMEPAGE_HUBBLE = bottomTabsPage11;
        BottomTabsPage bottomTabsPage12 = new BottomTabsPage("HOMEPAGE_AI_SEARCH", 11, "homepage_ai_search", "AI搜", "AI_SEARCH", "AI_SEARCH");
        HOMEPAGE_AI_SEARCH = bottomTabsPage12;
        BottomTabsPage bottomTabsPage13 = new BottomTabsPage("HOMEPAGE_DUOSHAN_DISCOVERY", 12, "homepage_duoshan_discovery", "探索", "DUOSHAN_DISCOVERY", "DUOSHAN_DISCOVERY");
        HOMEPAGE_DUOSHAN_DISCOVERY = bottomTabsPage13;
        BottomTabsPage[] bottomTabsPageArr = {bottomTabsPage, bottomTabsPage2, bottomTabsPage3, bottomTabsPage4, bottomTabsPage5, bottomTabsPage6, bottomTabsPage7, bottomTabsPage8, bottomTabsPage9, bottomTabsPage10, bottomTabsPage11, bottomTabsPage12, bottomTabsPage13};
        $VALUES = bottomTabsPageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomTabsPageArr);
    }

    public static BottomTabsPage valueOf(String str) {
        return (BottomTabsPage) Enum.valueOf(BottomTabsPage.class, str);
    }

    public BottomTabsPage(String str, int i, String str2, String str3, String str4, String str5) {
        this.id = str2;
        this.title = str3;
        this.tabName = str4;
        this.tetrisTabName = str5;
    }
}
