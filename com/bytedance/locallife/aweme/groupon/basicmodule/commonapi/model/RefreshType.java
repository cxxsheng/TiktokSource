package com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model;

import X.AnonymousClass0185;
import X.C975920bOV;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2RequestOptExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class RefreshType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshType[] $VALUES;
    public static final RefreshType CLICK_BOTTOM_NAV;
    public static final RefreshType CLICK_FEED_TAB;
    public static final RefreshType CLICK_ITEM;
    public static final RefreshType CLICK_POI_BUBBLE;
    public static final RefreshType COLLECT;
    public static final RefreshType COUPON_GET_SUCCESS;
    public static final RefreshType CROSS_ENTRANCE_REFRESH_FULLY;
    public static final RefreshType CROSS_ENTRANCE_REFRESH_PARTLY;
    public static final RefreshType DIAMOND_UPDATE;
    public static final RefreshType ENTER_NEARBY;
    public static final RefreshType FEED_CACHE_AFTER;
    public static final RefreshType INIT;
    public static final RefreshType INIT_SEARCH;
    public static final RefreshType JSB_TRIGGER_FEED;
    public static final RefreshType JSB_TRIGGER_FEED_RESOURCE;
    public static final RefreshType JSB_TRIGGER_FEED_RESOURCE_SETTING;
    public static final RefreshType JSB_TRIGGER_FEED_SETTING;
    public static final RefreshType JSB_TRIGGER_RESOURCE;
    public static final RefreshType JSB_TRIGGER_RESOURCE_SETTING;
    public static final RefreshType JSB_TRIGGER_SETTING;
    public static final RefreshType LOAD_MORE;
    public static final RefreshType ORDER_MSG;
    public static final RefreshType PERSONAL_RECOMMEND_CHANGE;
    public static final RefreshType POI_ARRIVE;
    public static final RefreshType PULL_DOWN;
    public static final RefreshType REFRESH_FULL_AND_DUAL;
    public static final RefreshType RETRY;
    public static final RefreshType SCROLL_X_ITEM;
    public static final RefreshType TRIGGER_RESOURCE;
    public static final RefreshType TRIGGER_SEARCH_V1;
    public static final RefreshType UNDERTAKE_AUTO_REFRESH;

    public static EnumEntries<RefreshType> getEntries() {
        return $ENTRIES;
    }

    public final boolean dependLifecycle() {
        if (this == REFRESH_FULL_AND_DUAL) {
            return true;
        }
        return false;
    }

    public final boolean hideGuideUp() {
        if (this == CLICK_BOTTOM_NAV) {
            return true;
        }
        return false;
    }

    public static RefreshType[] values() {
        return (RefreshType[]) $VALUES.clone();
    }

    public final boolean setLiveWindowConsumed() {
        if (this != PULL_DOWN && this != CLICK_BOTTOM_NAV) {
            return false;
        }
        return true;
    }

    public final boolean isJsbRefreshFeed() {
        if (this != JSB_TRIGGER_FEED && this != JSB_TRIGGER_FEED_RESOURCE && this != JSB_TRIGGER_FEED_SETTING && this != JSB_TRIGGER_FEED_RESOURCE_SETTING) {
            return false;
        }
        return true;
    }

    public final boolean showLoading() {
        if (this != INIT && this != PULL_DOWN && this != REFRESH_FULL_AND_DUAL && this != RETRY && this != CLICK_BOTTOM_NAV && this != UNDERTAKE_AUTO_REFRESH && this != FEED_CACHE_AFTER) {
            return false;
        }
        return true;
    }

    public final boolean hideBackFloat() {
        boolean z = AnonymousClass0185.LIZ;
        if (AnonymousClass0185.LIZ) {
            if (this == INIT || this == REFRESH_FULL_AND_DUAL || this == PULL_DOWN || this == CLICK_BOTTOM_NAV || this == UNDERTAKE_AUTO_REFRESH || this == CROSS_ENTRANCE_REFRESH_FULLY) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean scroll2Top() {
        if (((Boolean) NearbyC2RequestOptExperiment.LIZ.getValue()).booleanValue()) {
            if (this != PULL_DOWN && this != REFRESH_FULL_AND_DUAL && this != RETRY && this != CLICK_BOTTOM_NAV && this != UNDERTAKE_AUTO_REFRESH) {
                return false;
            }
            return true;
        }
        if (this != INIT && this != PULL_DOWN && this != REFRESH_FULL_AND_DUAL && this != RETRY && this != CLICK_BOTTOM_NAV && this != UNDERTAKE_AUTO_REFRESH) {
            return false;
        }
        return true;
    }

    static {
        RefreshType refreshType = new RefreshType("INIT", 0);
        INIT = refreshType;
        RefreshType refreshType2 = new RefreshType("INIT_SEARCH", 1);
        INIT_SEARCH = refreshType2;
        RefreshType refreshType3 = new RefreshType("PULL_DOWN", 2);
        PULL_DOWN = refreshType3;
        RefreshType refreshType4 = new RefreshType("REFRESH_FULL_AND_DUAL", 3);
        REFRESH_FULL_AND_DUAL = refreshType4;
        RefreshType refreshType5 = new RefreshType("LOAD_MORE", 4);
        LOAD_MORE = refreshType5;
        RefreshType refreshType6 = new RefreshType("RETRY", 5);
        RETRY = refreshType6;
        RefreshType refreshType7 = new RefreshType("CLICK_BOTTOM_NAV", 6);
        CLICK_BOTTOM_NAV = refreshType7;
        RefreshType refreshType8 = new RefreshType("UNDERTAKE_AUTO_REFRESH", 7);
        UNDERTAKE_AUTO_REFRESH = refreshType8;
        RefreshType refreshType9 = new RefreshType("COLLECT", 8);
        COLLECT = refreshType9;
        RefreshType refreshType10 = new RefreshType("POI_ARRIVE", 9);
        POI_ARRIVE = refreshType10;
        RefreshType refreshType11 = new RefreshType("CLICK_POI_BUBBLE", 10);
        CLICK_POI_BUBBLE = refreshType11;
        RefreshType refreshType12 = new RefreshType("SCROLL_X_ITEM", 11);
        SCROLL_X_ITEM = refreshType12;
        RefreshType refreshType13 = new RefreshType("CLICK_ITEM", 12);
        CLICK_ITEM = refreshType13;
        RefreshType refreshType14 = new RefreshType("ENTER_NEARBY", 13);
        ENTER_NEARBY = refreshType14;
        RefreshType refreshType15 = new RefreshType("ORDER_MSG", 14);
        ORDER_MSG = refreshType15;
        RefreshType refreshType16 = new RefreshType("COUPON_GET_SUCCESS", 15);
        COUPON_GET_SUCCESS = refreshType16;
        RefreshType refreshType17 = new RefreshType("CROSS_ENTRANCE_REFRESH_FULLY", 16);
        CROSS_ENTRANCE_REFRESH_FULLY = refreshType17;
        RefreshType refreshType18 = new RefreshType("CROSS_ENTRANCE_REFRESH_PARTLY", 17);
        CROSS_ENTRANCE_REFRESH_PARTLY = refreshType18;
        RefreshType refreshType19 = new RefreshType("CLICK_FEED_TAB", 18);
        CLICK_FEED_TAB = refreshType19;
        RefreshType refreshType20 = new RefreshType("TRIGGER_RESOURCE", 19);
        TRIGGER_RESOURCE = refreshType20;
        RefreshType refreshType21 = new RefreshType("TRIGGER_SEARCH_V1", 20);
        TRIGGER_SEARCH_V1 = refreshType21;
        RefreshType refreshType22 = new RefreshType("FEED_CACHE_AFTER", 21);
        FEED_CACHE_AFTER = refreshType22;
        RefreshType refreshType23 = new RefreshType("JSB_TRIGGER_FEED", 22);
        JSB_TRIGGER_FEED = refreshType23;
        RefreshType refreshType24 = new RefreshType("JSB_TRIGGER_RESOURCE", 23);
        JSB_TRIGGER_RESOURCE = refreshType24;
        RefreshType refreshType25 = new RefreshType("JSB_TRIGGER_SETTING", 24);
        JSB_TRIGGER_SETTING = refreshType25;
        RefreshType refreshType26 = new RefreshType("JSB_TRIGGER_FEED_RESOURCE", 25);
        JSB_TRIGGER_FEED_RESOURCE = refreshType26;
        RefreshType refreshType27 = new RefreshType("JSB_TRIGGER_FEED_SETTING", 26);
        JSB_TRIGGER_FEED_SETTING = refreshType27;
        RefreshType refreshType28 = new RefreshType("JSB_TRIGGER_RESOURCE_SETTING", 27);
        JSB_TRIGGER_RESOURCE_SETTING = refreshType28;
        RefreshType refreshType29 = new RefreshType("JSB_TRIGGER_FEED_RESOURCE_SETTING", 28);
        JSB_TRIGGER_FEED_RESOURCE_SETTING = refreshType29;
        RefreshType refreshType30 = new RefreshType("DIAMOND_UPDATE", 29);
        DIAMOND_UPDATE = refreshType30;
        RefreshType refreshType31 = new RefreshType("PERSONAL_RECOMMEND_CHANGE", 30);
        PERSONAL_RECOMMEND_CHANGE = refreshType31;
        RefreshType[] refreshTypeArr = {refreshType, refreshType2, refreshType3, refreshType4, refreshType5, refreshType6, refreshType7, refreshType8, refreshType9, refreshType10, refreshType11, refreshType12, refreshType13, refreshType14, refreshType15, refreshType16, refreshType17, refreshType18, refreshType19, refreshType20, refreshType21, refreshType22, refreshType23, refreshType24, refreshType25, refreshType26, refreshType27, refreshType28, refreshType29, refreshType30, refreshType31};
        $VALUES = refreshTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshTypeArr);
    }

    public static RefreshType valueOf(String str) {
        return (RefreshType) Enum.valueOf(RefreshType.class, str);
    }

    public final boolean notRefreshCheck(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (C975920bOV.LIZIZ(pageType)) {
            if (this == CLICK_FEED_TAB || this == PULL_DOWN || this == CLICK_BOTTOM_NAV || this == LOAD_MORE || this == FEED_CACHE_AFTER) {
                return true;
            }
            return false;
        }
        return false;
    }

    public RefreshType(String str, int i) {
    }
}
