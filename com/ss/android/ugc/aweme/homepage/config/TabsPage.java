package com.ss.android.ugc.aweme.homepage.config;

import X.C1BXN;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Deprecated(message = "已废弃，禁止改动")
/* loaded from: classes42.dex */
public final class TabsPage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabsPage[] $VALUES;
    public static final TabsPage HOMEPAGE_FAMILIAR;
    public static final TabsPage HOMEPAGE_FOLLOW;
    public static final TabsPage HOMEPAGE_HOT;
    public static final TabsPage HOMEPAGE_LEARNING;
    public static final TabsPage HOMEPAGE_MALL;
    public static final TabsPage HOMEPAGE_MULTIPLE_CONTENT;
    public static final TabsPage HOMEPAGE_NEARBY;
    public static final TabsPage HOMEPAGE_NOVEL_LITE;
    public static final TabsPage HOMEPAGE_PAD_CAMPAIGN;
    public static final TabsPage HOMEPAGE_PAD_CINEMA;
    public static final TabsPage HOMEPAGE_PAD_GAME;
    public static final TabsPage HOMEPAGE_PAD_HOT;
    public static final TabsPage HOMEPAGE_PAD_KIDS;
    public static final TabsPage HOMEPAGE_PAD_WEB;
    public static final TabsPage HOMEPAGE_SHOPPING_LITE;
    public static final TabsPage HOMEPAGE_TAB_HANGOUT;
    public static final TabsPage HOMEPAGE_TAB_LIVE;
    public static final TabsPage HOMEPAGE_TAB_VIDEO_HOTSOON;
    public static final TabsPage HOMEPAGE_XTAB;
    public final String enterFrom;
    public final String eventType;
    public final String id;
    public final String title;
    public final int type;

    public static EnumEntries<TabsPage> getEntries() {
        return $ENTRIES;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public static TabsPage[] values() {
        return (TabsPage[]) $VALUES.clone();
    }

    static {
        C1BXN c1bxn = C1BXN.LIZIZ;
        TabsPage tabsPage = new TabsPage(0, 0, "HOMEPAGE_HOT", "homepage_hot", "推荐", "homepage_hot", c1bxn.K7(0));
        HOMEPAGE_HOT = tabsPage;
        TabsPage tabsPage2 = new TabsPage(1, 1, "HOMEPAGE_FOLLOW", "homepage_follow", "关注", "homepage_follow", c1bxn.K7(1));
        HOMEPAGE_FOLLOW = tabsPage2;
        TabsPage tabsPage3 = new TabsPage(2, 7, "HOMEPAGE_NEARBY", "homepage_nearby", "同城", "nearby", c1bxn.K7(7));
        HOMEPAGE_NEARBY = tabsPage3;
        TabsPage tabsPage4 = new TabsPage(3, 22, "HOMEPAGE_FAMILIAR", "homepage_familiar", "朋友", "homepage_familiar", c1bxn.K7(22));
        HOMEPAGE_FAMILIAR = tabsPage4;
        TabsPage tabsPage5 = new TabsPage(4, 37, "HOMEPAGE_MALL", "homepage_mall", "商城", "homepage_ecom", c1bxn.K7(37));
        HOMEPAGE_MALL = tabsPage5;
        TabsPage tabsPage6 = new TabsPage(5, 31, "HOMEPAGE_LEARNING", "homepage_learning", "学习", "homepage_learn", c1bxn.K7(31));
        HOMEPAGE_LEARNING = tabsPage6;
        TabsPage tabsPage7 = new TabsPage(6, 50, "HOMEPAGE_PAD_GAME", "homepage_pad_game", "看游戏", "homepage_pad_game", "homepage_pad_game");
        HOMEPAGE_PAD_GAME = tabsPage7;
        TabsPage tabsPage8 = new TabsPage(7, 53, "HOMEPAGE_PAD_CAMPAIGN", "homepage_pad_campaign", "活动", "homepage_pad_campaign", "pad_campaign");
        HOMEPAGE_PAD_CAMPAIGN = tabsPage8;
        TabsPage tabsPage9 = new TabsPage(8, 54, "HOMEPAGE_PAD_HOT", "homepage_pad_hot", "热点", "homepage_pad_hot", "homepage_pad_hot");
        HOMEPAGE_PAD_HOT = tabsPage9;
        TabsPage tabsPage10 = new TabsPage(9, 55, "HOMEPAGE_PAD_WEB", "homepage_pad_web", "h5", "homepage_pad_web", c1bxn.K7(55));
        HOMEPAGE_PAD_WEB = tabsPage10;
        TabsPage tabsPage11 = new TabsPage(10, 30, "HOMEPAGE_XTAB", "homepage_xtab", "xtab", "xtab", c1bxn.R7());
        HOMEPAGE_XTAB = tabsPage11;
        TabsPage tabsPage12 = new TabsPage(11, 49, "HOMEPAGE_TAB_LIVE", "homepage_tablive", "直播", "homepage_tablive", c1bxn.K7(49));
        HOMEPAGE_TAB_LIVE = tabsPage12;
        TabsPage tabsPage13 = new TabsPage(12, 52, "HOMEPAGE_SHOPPING_LITE", "homepage_shopping_lite", "逛街", "homepage_shopping_lite", "homepage_shopping_lite");
        HOMEPAGE_SHOPPING_LITE = tabsPage13;
        TabsPage tabsPage14 = new TabsPage(13, 39, "HOMEPAGE_TAB_HANGOUT", "homepage_hangout", c1bxn.Y7(), "homepage_hangout", c1bxn.K7(39));
        HOMEPAGE_TAB_HANGOUT = tabsPage14;
        TabsPage tabsPage15 = new TabsPage(14, 57, "HOMEPAGE_PAD_CINEMA", "homepage_pad_cinema", "放映厅", "homepage_pad_cinema", "homepage_pad_cinema");
        HOMEPAGE_PAD_CINEMA = tabsPage15;
        TabsPage tabsPage16 = new TabsPage(15, 73, "HOMEPAGE_PAD_KIDS", "homepage_pad_kids", "少儿", "homepage_pad_kids", "homepage_pad_kids");
        HOMEPAGE_PAD_KIDS = tabsPage16;
        TabsPage tabsPage17 = new TabsPage(16, 64, "HOMEPAGE_NOVEL_LITE", "homepage_novel_lite", "小说", "homepage_novel_lite", c1bxn.K7(64));
        HOMEPAGE_NOVEL_LITE = tabsPage17;
        TabsPage tabsPage18 = new TabsPage(17, 72, "HOMEPAGE_TAB_VIDEO_HOTSOON", "homepage_video_hotsoon", "视频", "homepage_video_hotsoon", c1bxn.K7(72));
        HOMEPAGE_TAB_VIDEO_HOTSOON = tabsPage18;
        TabsPage tabsPage19 = new TabsPage(18, 70, "HOMEPAGE_MULTIPLE_CONTENT", "homepage_fusion_content", "频道", "homepage_multiple_content", c1bxn.K7(70));
        HOMEPAGE_MULTIPLE_CONTENT = tabsPage19;
        TabsPage[] tabsPageArr = {tabsPage, tabsPage2, tabsPage3, tabsPage4, tabsPage5, tabsPage6, tabsPage7, tabsPage8, tabsPage9, tabsPage10, tabsPage11, tabsPage12, tabsPage13, tabsPage14, tabsPage15, tabsPage16, tabsPage17, tabsPage18, tabsPage19};
        $VALUES = tabsPageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabsPageArr);
    }

    public static TabsPage valueOf(String str) {
        return (TabsPage) Enum.valueOf(TabsPage.class, str);
    }

    public TabsPage(int i, int i2, String str, String str2, String str3, String str4, String str5) {
        this.id = str2;
        this.title = str3;
        this.type = i2;
        this.eventType = str4;
        this.enterFrom = str5;
    }
}
