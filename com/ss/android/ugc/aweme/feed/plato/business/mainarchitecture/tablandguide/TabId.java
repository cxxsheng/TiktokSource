package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class TabId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabId[] $VALUES;
    public static final TabId HOMEPAGE_ACTIVITY;
    public static final TabId HOMEPAGE_ACTIVITY_2;
    public static final TabId HOMEPAGE_ACTIVITY_3;
    public static final TabId HOMEPAGE_CAMPAIGN;
    public static final TabId HOMEPAGE_FAMILIAR;
    public static final TabId HOMEPAGE_FLOWER;
    public static final TabId HOMEPAGE_FOLLOW;
    public static final TabId HOMEPAGE_GAME;
    public static final TabId HOMEPAGE_GROUPON;
    public static final TabId HOMEPAGE_HANGOUT;
    public static final TabId HOMEPAGE_HOT;
    public static final TabId HOMEPAGE_LEARNING;
    public static final TabId HOMEPAGE_LIVE;
    public static final TabId HOMEPAGE_MALL;
    public static final TabId HOMEPAGE_MEDIUM_VIDEO;
    public static final TabId HOMEPAGE_MORE;
    public static final TabId HOMEPAGE_NEARBY;
    public static final TabId HOMEPAGE_OLYMPIC;
    public static final TabId HOMEPAGE_PAD_HOT;
    public static final TabId HOMEPAGE_SHOPPING_LITE;
    public static final TabId UNSUPPORT;
    public int type;
    public String value;

    public static EnumEntries<TabId> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public static TabId[] values() {
        return (TabId[]) $VALUES.clone();
    }

    static {
        TabId tabId = new TabId(0, 1, "HOMEPAGE_HOT", "homepage_hot");
        HOMEPAGE_HOT = tabId;
        TabId tabId2 = new TabId(1, 2, "HOMEPAGE_FOLLOW", "homepage_follow");
        HOMEPAGE_FOLLOW = tabId2;
        TabId tabId3 = new TabId(2, 3, "HOMEPAGE_FAMILIAR", "homepage_familiar");
        HOMEPAGE_FAMILIAR = tabId3;
        TabId tabId4 = new TabId(3, 4, "HOMEPAGE_NEARBY", "homepage_nearby");
        HOMEPAGE_NEARBY = tabId4;
        TabId tabId5 = new TabId(4, 5, "HOMEPAGE_MALL", "homepage_mall");
        HOMEPAGE_MALL = tabId5;
        TabId tabId6 = new TabId(5, 6, "HOMEPAGE_HANGOUT", "homepage_hangout");
        HOMEPAGE_HANGOUT = tabId6;
        TabId tabId7 = new TabId(6, 7, "HOMEPAGE_PAD_HOT", "homepage_pad_hot");
        HOMEPAGE_PAD_HOT = tabId7;
        TabId tabId8 = new TabId(7, 8, "HOMEPAGE_GAME", "homepage_pad_game");
        HOMEPAGE_GAME = tabId8;
        TabId tabId9 = new TabId(8, 9, "HOMEPAGE_LEARNING", "homepage_learning");
        HOMEPAGE_LEARNING = tabId9;
        TabId tabId10 = new TabId(9, 11, "HOMEPAGE_FLOWER", "homepage_flower");
        HOMEPAGE_FLOWER = tabId10;
        TabId tabId11 = new TabId(10, 15, "HOMEPAGE_CAMPAIGN", "homepage_pad_campaign");
        HOMEPAGE_CAMPAIGN = tabId11;
        TabId tabId12 = new TabId(11, 16, "HOMEPAGE_MORE", "homepage_more");
        HOMEPAGE_MORE = tabId12;
        TabId tabId13 = new TabId(12, 17, "HOMEPAGE_LIVE", "homepage_tablive");
        HOMEPAGE_LIVE = tabId13;
        TabId tabId14 = new TabId(13, 18, "HOMEPAGE_OLYMPIC", "homepage_olympic");
        HOMEPAGE_OLYMPIC = tabId14;
        TabId tabId15 = new TabId(14, 19, "HOMEPAGE_SHOPPING_LITE", "homepage_shopping_lite");
        HOMEPAGE_SHOPPING_LITE = tabId15;
        TabId tabId16 = new TabId(15, 20, "HOMEPAGE_GROUPON", "homepage_groupon");
        HOMEPAGE_GROUPON = tabId16;
        TabId tabId17 = new TabId(16, 22, "HOMEPAGE_MEDIUM_VIDEO", "homepage_mediumvideo");
        HOMEPAGE_MEDIUM_VIDEO = tabId17;
        TabId tabId18 = new TabId(17, 101, "HOMEPAGE_ACTIVITY", "homepage_activity");
        HOMEPAGE_ACTIVITY = tabId18;
        TabId tabId19 = new TabId(18, 102, "HOMEPAGE_ACTIVITY_2", "homepage_activity2");
        HOMEPAGE_ACTIVITY_2 = tabId19;
        TabId tabId20 = new TabId(19, 103, "HOMEPAGE_ACTIVITY_3", "homepage_activity3");
        HOMEPAGE_ACTIVITY_3 = tabId20;
        TabId tabId21 = new TabId(20, 0, "UNSUPPORT", "UnSupport");
        UNSUPPORT = tabId21;
        TabId[] tabIdArr = {tabId, tabId2, tabId3, tabId4, tabId5, tabId6, tabId7, tabId8, tabId9, tabId10, tabId11, tabId12, tabId13, tabId14, tabId15, tabId16, tabId17, tabId18, tabId19, tabId20, tabId21};
        $VALUES = tabIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabIdArr);
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }

    public static TabId valueOf(String str) {
        return (TabId) Enum.valueOf(TabId.class, str);
    }

    public TabId(int i, int i2, String str, String str2) {
        this.value = str2;
        this.type = i2;
    }
}
