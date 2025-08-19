package com.ss.android.ugc.aweme.feed.plato.business.search.longbar.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class SearchLongBarScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchLongBarScene[] $VALUES;
    public static final SearchLongBarScene ANTI_ADDICTION;
    public static final SearchLongBarScene AWEME_STRATEGY;
    public static final SearchLongBarScene COLD_LAUNCH;
    public static final SearchLongBarScene HOMEPAGE_BUBBLE;
    public static final SearchLongBarScene PAGE_VISIBILITY_CHANGE;
    public static final SearchLongBarScene REFRESH;
    public static final SearchLongBarScene SEARCH_TIPS;
    public static final SearchLongBarScene SWIPE_RIGHT;
    public static final SearchLongBarScene SWIPE_UP;
    public static final SearchLongBarScene TITLE_BAR_VISIBILITY;
    public static final SearchLongBarScene TOP_VIEW_AWEME;
    public static final SearchLongBarScene TOP_VIEW_SPLASH;
    public static final SearchLongBarScene VIEWPAGER_POSITION_CHANGE;

    public static EnumEntries<SearchLongBarScene> getEntries() {
        return $ENTRIES;
    }

    public static SearchLongBarScene[] values() {
        return (SearchLongBarScene[]) $VALUES.clone();
    }

    static {
        SearchLongBarScene searchLongBarScene = new SearchLongBarScene("COLD_LAUNCH", 0);
        COLD_LAUNCH = searchLongBarScene;
        SearchLongBarScene searchLongBarScene2 = new SearchLongBarScene("AWEME_STRATEGY", 1);
        AWEME_STRATEGY = searchLongBarScene2;
        SearchLongBarScene searchLongBarScene3 = new SearchLongBarScene("REFRESH", 2);
        REFRESH = searchLongBarScene3;
        SearchLongBarScene searchLongBarScene4 = new SearchLongBarScene("SWIPE_UP", 3);
        SWIPE_UP = searchLongBarScene4;
        SearchLongBarScene searchLongBarScene5 = new SearchLongBarScene("SWIPE_RIGHT", 4);
        SWIPE_RIGHT = searchLongBarScene5;
        SearchLongBarScene searchLongBarScene6 = new SearchLongBarScene("PAGE_VISIBILITY_CHANGE", 5);
        PAGE_VISIBILITY_CHANGE = searchLongBarScene6;
        SearchLongBarScene searchLongBarScene7 = new SearchLongBarScene("TITLE_BAR_VISIBILITY", 6);
        TITLE_BAR_VISIBILITY = searchLongBarScene7;
        SearchLongBarScene searchLongBarScene8 = new SearchLongBarScene("VIEWPAGER_POSITION_CHANGE", 7);
        VIEWPAGER_POSITION_CHANGE = searchLongBarScene8;
        SearchLongBarScene searchLongBarScene9 = new SearchLongBarScene("SEARCH_TIPS", 8);
        SEARCH_TIPS = searchLongBarScene9;
        SearchLongBarScene searchLongBarScene10 = new SearchLongBarScene("TOP_VIEW_SPLASH", 9);
        TOP_VIEW_SPLASH = searchLongBarScene10;
        SearchLongBarScene searchLongBarScene11 = new SearchLongBarScene("TOP_VIEW_AWEME", 10);
        TOP_VIEW_AWEME = searchLongBarScene11;
        SearchLongBarScene searchLongBarScene12 = new SearchLongBarScene("ANTI_ADDICTION", 11);
        ANTI_ADDICTION = searchLongBarScene12;
        SearchLongBarScene searchLongBarScene13 = new SearchLongBarScene("HOMEPAGE_BUBBLE", 12);
        HOMEPAGE_BUBBLE = searchLongBarScene13;
        SearchLongBarScene[] searchLongBarSceneArr = {searchLongBarScene, searchLongBarScene2, searchLongBarScene3, searchLongBarScene4, searchLongBarScene5, searchLongBarScene6, searchLongBarScene7, searchLongBarScene8, searchLongBarScene9, searchLongBarScene10, searchLongBarScene11, searchLongBarScene12, searchLongBarScene13};
        $VALUES = searchLongBarSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchLongBarSceneArr);
    }

    public static SearchLongBarScene valueOf(String str) {
        return (SearchLongBarScene) Enum.valueOf(SearchLongBarScene.class, str);
    }

    public SearchLongBarScene(String str, int i) {
    }
}
