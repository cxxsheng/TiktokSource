package com.ss.android.ugc.aweme.poi.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes48.dex */
public final class TraceBizTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TraceBizTag[] $VALUES;
    public static final TraceBizTag LIVE_AUTO_DRAW;
    public static final TraceBizTag LIVE_COLLECT;
    public static final TraceBizTag LIVE_EXPLAIN_CARD;
    public static final TraceBizTag LIVE_SHARE;
    public static final TraceBizTag LIVE_SHELF;
    public static final TraceBizTag MALL_DIAMOND;
    public static final TraceBizTag MALL_FEED;
    public static final TraceBizTag MALL_HOME_PAGE;
    public static final TraceBizTag NEARBY_FEED;
    public static final TraceBizTag POI_DETAIL;
    public static final TraceBizTag PRODUCT_DETAIL;
    public final String v;

    public static EnumEntries<TraceBizTag> getEntries() {
        return $ENTRIES;
    }

    public final String getV() {
        return this.v;
    }

    public static TraceBizTag[] values() {
        return (TraceBizTag[]) $VALUES.clone();
    }

    static {
        TraceBizTag traceBizTag = new TraceBizTag("POI_DETAIL", 0, "poi_detail");
        POI_DETAIL = traceBizTag;
        TraceBizTag traceBizTag2 = new TraceBizTag("PRODUCT_DETAIL", 1, "product_detail");
        PRODUCT_DETAIL = traceBizTag2;
        TraceBizTag traceBizTag3 = new TraceBizTag("LIVE_SHELF", 2, "live_shelf");
        LIVE_SHELF = traceBizTag3;
        TraceBizTag traceBizTag4 = new TraceBizTag("LIVE_EXPLAIN_CARD", 3, "live_explanation_card");
        LIVE_EXPLAIN_CARD = traceBizTag4;
        TraceBizTag traceBizTag5 = new TraceBizTag("LIVE_SHARE", 4, "live_share_get");
        LIVE_SHARE = traceBizTag5;
        TraceBizTag traceBizTag6 = new TraceBizTag("LIVE_COLLECT", 5, "live_collect_return");
        LIVE_COLLECT = traceBizTag6;
        TraceBizTag traceBizTag7 = new TraceBizTag("LIVE_AUTO_DRAW", 6, "live_auto_draw");
        LIVE_AUTO_DRAW = traceBizTag7;
        TraceBizTag traceBizTag8 = new TraceBizTag("MALL_DIAMOND", 7, "mall_diamond_position");
        MALL_DIAMOND = traceBizTag8;
        TraceBizTag traceBizTag9 = new TraceBizTag("MALL_FEED", 8, "mall_feed");
        MALL_FEED = traceBizTag9;
        TraceBizTag traceBizTag10 = new TraceBizTag("NEARBY_FEED", 9, "nearby_feed");
        NEARBY_FEED = traceBizTag10;
        TraceBizTag traceBizTag11 = new TraceBizTag("MALL_HOME_PAGE", 10, "mall_home_page");
        MALL_HOME_PAGE = traceBizTag11;
        TraceBizTag[] traceBizTagArr = {traceBizTag, traceBizTag2, traceBizTag3, traceBizTag4, traceBizTag5, traceBizTag6, traceBizTag7, traceBizTag8, traceBizTag9, traceBizTag10, traceBizTag11};
        $VALUES = traceBizTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(traceBizTagArr);
    }

    public static TraceBizTag valueOf(String str) {
        return (TraceBizTag) Enum.valueOf(TraceBizTag.class, str);
    }

    public TraceBizTag(String str, int i, String str2) {
        this.v = str2;
    }
}
