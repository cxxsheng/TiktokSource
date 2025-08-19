package com.ss.android.ugc.aweme.comment.widgets.header;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class TopBarBusinessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopBarBusinessType[] $VALUES;
    public static final TopBarBusinessType AD_CARD;
    public static final TopBarBusinessType FOOD_TAKEOUT;
    public static final TopBarBusinessType GENERAL_ANCHOR;
    public static final TopBarBusinessType INSTANT;
    public static final TopBarBusinessType MEDIUM;
    public static final TopBarBusinessType MICRO_APP;
    public static final TopBarBusinessType NATIONAL_TASK;
    public static final TopBarBusinessType NONE;
    public static final TopBarBusinessType NOVEL_BOOK;
    public static final TopBarBusinessType PLAYLET_RECOMMEND;
    public static final TopBarBusinessType POI;
    public static final TopBarBusinessType POI_CATEGORY;
    public static final TopBarBusinessType POI_TRADE;
    public static final TopBarBusinessType PRODUCT_ENTRANCE;
    public static final TopBarBusinessType PUSH_SEARCH;
    public static final TopBarBusinessType RELATED_MUSIC;
    public static final TopBarBusinessType RELATED_SEARCH;
    public static final TopBarBusinessType STAR_ATLAS;
    public static final TopBarBusinessType YingShiZong;
    public final String type;

    public static EnumEntries<TopBarBusinessType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static TopBarBusinessType[] values() {
        return (TopBarBusinessType[]) $VALUES.clone();
    }

    static {
        TopBarBusinessType topBarBusinessType = new TopBarBusinessType("NONE", 0, "none");
        NONE = topBarBusinessType;
        TopBarBusinessType topBarBusinessType2 = new TopBarBusinessType("AD_CARD", 1, "ad_card");
        AD_CARD = topBarBusinessType2;
        TopBarBusinessType topBarBusinessType3 = new TopBarBusinessType("MEDIUM", 2, "medium");
        MEDIUM = topBarBusinessType3;
        TopBarBusinessType topBarBusinessType4 = new TopBarBusinessType("MICRO_APP", 3, "micro_app");
        MICRO_APP = topBarBusinessType4;
        TopBarBusinessType topBarBusinessType5 = new TopBarBusinessType("PRODUCT_ENTRANCE", 4, "product_entrance");
        PRODUCT_ENTRANCE = topBarBusinessType5;
        TopBarBusinessType topBarBusinessType6 = new TopBarBusinessType("POI_TRADE", 5, "poi_trade");
        POI_TRADE = topBarBusinessType6;
        TopBarBusinessType topBarBusinessType7 = new TopBarBusinessType("POI_CATEGORY", 6, "poi_category");
        POI_CATEGORY = topBarBusinessType7;
        TopBarBusinessType topBarBusinessType8 = new TopBarBusinessType("POI", 7, "poi");
        POI = topBarBusinessType8;
        TopBarBusinessType topBarBusinessType9 = new TopBarBusinessType("INSTANT", 8, "instant");
        INSTANT = topBarBusinessType9;
        TopBarBusinessType topBarBusinessType10 = new TopBarBusinessType("FOOD_TAKEOUT", 9, "food_takeout");
        FOOD_TAKEOUT = topBarBusinessType10;
        TopBarBusinessType topBarBusinessType11 = new TopBarBusinessType("GENERAL_ANCHOR", 10, "general_anchor");
        GENERAL_ANCHOR = topBarBusinessType11;
        TopBarBusinessType topBarBusinessType12 = new TopBarBusinessType("RELATED_SEARCH", 11, "related_search");
        RELATED_SEARCH = topBarBusinessType12;
        TopBarBusinessType topBarBusinessType13 = new TopBarBusinessType("PUSH_SEARCH", 12, "push_search");
        PUSH_SEARCH = topBarBusinessType13;
        TopBarBusinessType topBarBusinessType14 = new TopBarBusinessType("RELATED_MUSIC", 13, "related_music");
        RELATED_MUSIC = topBarBusinessType14;
        TopBarBusinessType topBarBusinessType15 = new TopBarBusinessType("NATIONAL_TASK", 14, "national_task");
        NATIONAL_TASK = topBarBusinessType15;
        TopBarBusinessType topBarBusinessType16 = new TopBarBusinessType("STAR_ATLAS", 15, "star_atlas");
        STAR_ATLAS = topBarBusinessType16;
        TopBarBusinessType topBarBusinessType17 = new TopBarBusinessType("NOVEL_BOOK", 16, "novel_book");
        NOVEL_BOOK = topBarBusinessType17;
        TopBarBusinessType topBarBusinessType18 = new TopBarBusinessType("YingShiZong", 17, "yingshizong");
        YingShiZong = topBarBusinessType18;
        TopBarBusinessType topBarBusinessType19 = new TopBarBusinessType("PLAYLET_RECOMMEND", 18, "playlet_recommend");
        PLAYLET_RECOMMEND = topBarBusinessType19;
        TopBarBusinessType[] topBarBusinessTypeArr = {topBarBusinessType, topBarBusinessType2, topBarBusinessType3, topBarBusinessType4, topBarBusinessType5, topBarBusinessType6, topBarBusinessType7, topBarBusinessType8, topBarBusinessType9, topBarBusinessType10, topBarBusinessType11, topBarBusinessType12, topBarBusinessType13, topBarBusinessType14, topBarBusinessType15, topBarBusinessType16, topBarBusinessType17, topBarBusinessType18, topBarBusinessType19};
        $VALUES = topBarBusinessTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(topBarBusinessTypeArr);
    }

    public static TopBarBusinessType valueOf(String str) {
        return (TopBarBusinessType) Enum.valueOf(TopBarBusinessType.class, str);
    }

    public TopBarBusinessType(String str, int i, String str2) {
        this.type = str2;
    }
}
