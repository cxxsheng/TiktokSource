package com.ss.android.ugc.aweme.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class NavigationBarColorCaller {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NavigationBarColorCaller[] $VALUES;
    public static final NavigationBarColorCaller BOTTOM_TAB_SET_BACKGROUND;
    public static final NavigationBarColorCaller COMMENT_FEED_CLOSE;
    public static final NavigationBarColorCaller COMMENT_FEED_SHOW;
    public static final NavigationBarColorCaller COMMENT_PANEL_CLOSE;
    public static final NavigationBarColorCaller COMMENT_PANEL_SHOW;
    public static final NavigationBarColorCaller HOME_SIDE_BAR_OPEN;
    public static final NavigationBarColorCaller HP_DEBUG;
    public static final NavigationBarColorCaller INTEREST_ACTIVITY_START;

    public static EnumEntries<NavigationBarColorCaller> getEntries() {
        return $ENTRIES;
    }

    public static NavigationBarColorCaller[] values() {
        return (NavigationBarColorCaller[]) $VALUES.clone();
    }

    static {
        NavigationBarColorCaller navigationBarColorCaller = new NavigationBarColorCaller("HP_DEBUG", 0);
        HP_DEBUG = navigationBarColorCaller;
        NavigationBarColorCaller navigationBarColorCaller2 = new NavigationBarColorCaller("BOTTOM_TAB_SET_BACKGROUND", 1);
        BOTTOM_TAB_SET_BACKGROUND = navigationBarColorCaller2;
        NavigationBarColorCaller navigationBarColorCaller3 = new NavigationBarColorCaller("COMMENT_PANEL_SHOW", 2);
        COMMENT_PANEL_SHOW = navigationBarColorCaller3;
        NavigationBarColorCaller navigationBarColorCaller4 = new NavigationBarColorCaller("COMMENT_PANEL_CLOSE", 3);
        COMMENT_PANEL_CLOSE = navigationBarColorCaller4;
        NavigationBarColorCaller navigationBarColorCaller5 = new NavigationBarColorCaller("COMMENT_FEED_SHOW", 4);
        COMMENT_FEED_SHOW = navigationBarColorCaller5;
        NavigationBarColorCaller navigationBarColorCaller6 = new NavigationBarColorCaller("COMMENT_FEED_CLOSE", 5);
        COMMENT_FEED_CLOSE = navigationBarColorCaller6;
        NavigationBarColorCaller navigationBarColorCaller7 = new NavigationBarColorCaller("HOME_SIDE_BAR_OPEN", 6);
        HOME_SIDE_BAR_OPEN = navigationBarColorCaller7;
        NavigationBarColorCaller navigationBarColorCaller8 = new NavigationBarColorCaller("INTEREST_ACTIVITY_START", 7);
        INTEREST_ACTIVITY_START = navigationBarColorCaller8;
        NavigationBarColorCaller[] navigationBarColorCallerArr = {navigationBarColorCaller, navigationBarColorCaller2, navigationBarColorCaller3, navigationBarColorCaller4, navigationBarColorCaller5, navigationBarColorCaller6, navigationBarColorCaller7, navigationBarColorCaller8};
        $VALUES = navigationBarColorCallerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(navigationBarColorCallerArr);
    }

    public static NavigationBarColorCaller valueOf(String str) {
        return (NavigationBarColorCaller) Enum.valueOf(NavigationBarColorCaller.class, str);
    }

    public NavigationBarColorCaller(String str, int i) {
    }
}
