package com.ss.android.ugc.aweme.homepage.multitabs.utils;

import com.ss.android.ugc.aweme.homepage.config.TabsPage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class MultiTabBubble {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiTabBubble[] $VALUES;
    public static final MultiTabBubble FOLLOW;
    public static final MultiTabBubble MALL_GUIDE;
    public static final MultiTabBubble MALL_GUIDE_FULL_FOR_FOLLOW_MULTI_TAB;
    public static final MultiTabBubble NEARBY_CLOD_LAUNCH;
    public static final MultiTabBubble NEARBY_GUIDE_DOUBLE_LINE;
    public static final MultiTabBubble NEARBY_GUIDE_FULL;
    public static final MultiTabBubble NEARBY_ON_RECOMMEND;
    public static final MultiTabBubble RECOMMEND;
    public static final MultiTabBubble XTAB_NEARBY_ON_RECOMMEND;
    public static final MultiTabBubble XTAB_POPOVER;
    public final String tabId;

    public static EnumEntries<MultiTabBubble> getEntries() {
        return $ENTRIES;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public static MultiTabBubble[] values() {
        return (MultiTabBubble[]) $VALUES.clone();
    }

    static {
        MultiTabBubble multiTabBubble = new MultiTabBubble("RECOMMEND", 0, TabsPage.HOMEPAGE_HOT.getId());
        RECOMMEND = multiTabBubble;
        TabsPage tabsPage = TabsPage.HOMEPAGE_FOLLOW;
        MultiTabBubble multiTabBubble2 = new MultiTabBubble("FOLLOW", 1, tabsPage.getId());
        FOLLOW = multiTabBubble2;
        TabsPage tabsPage2 = TabsPage.HOMEPAGE_NEARBY;
        MultiTabBubble multiTabBubble3 = new MultiTabBubble("NEARBY_CLOD_LAUNCH", 2, tabsPage2.getId());
        NEARBY_CLOD_LAUNCH = multiTabBubble3;
        MultiTabBubble multiTabBubble4 = new MultiTabBubble("NEARBY_ON_RECOMMEND", 3, tabsPage2.getId());
        NEARBY_ON_RECOMMEND = multiTabBubble4;
        TabsPage tabsPage3 = TabsPage.HOMEPAGE_XTAB;
        MultiTabBubble multiTabBubble5 = new MultiTabBubble("XTAB_NEARBY_ON_RECOMMEND", 4, tabsPage3.getId());
        XTAB_NEARBY_ON_RECOMMEND = multiTabBubble5;
        MultiTabBubble multiTabBubble6 = new MultiTabBubble("NEARBY_GUIDE_FULL", 5, tabsPage2.getId());
        NEARBY_GUIDE_FULL = multiTabBubble6;
        MultiTabBubble multiTabBubble7 = new MultiTabBubble("XTAB_POPOVER", 6, tabsPage3.getId());
        XTAB_POPOVER = multiTabBubble7;
        MultiTabBubble multiTabBubble8 = new MultiTabBubble("NEARBY_GUIDE_DOUBLE_LINE", 7, tabsPage2.getId());
        NEARBY_GUIDE_DOUBLE_LINE = multiTabBubble8;
        MultiTabBubble multiTabBubble9 = new MultiTabBubble("MALL_GUIDE_FULL_FOR_FOLLOW_MULTI_TAB", 8, tabsPage.getId());
        MALL_GUIDE_FULL_FOR_FOLLOW_MULTI_TAB = multiTabBubble9;
        MultiTabBubble multiTabBubble10 = new MultiTabBubble("MALL_GUIDE", 9, TabsPage.HOMEPAGE_MALL.getId());
        MALL_GUIDE = multiTabBubble10;
        MultiTabBubble[] multiTabBubbleArr = {multiTabBubble, multiTabBubble2, multiTabBubble3, multiTabBubble4, multiTabBubble5, multiTabBubble6, multiTabBubble7, multiTabBubble8, multiTabBubble9, multiTabBubble10};
        $VALUES = multiTabBubbleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiTabBubbleArr);
    }

    public static MultiTabBubble valueOf(String str) {
        return (MultiTabBubble) Enum.valueOf(MultiTabBubble.class, str);
    }

    public MultiTabBubble(String str, int i, String str2) {
        this.tabId = str2;
    }
}
