package com.ss.android.ugc.aweme.c2page.common;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class C2Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2Scene[] $VALUES;

    @SerializedName("recommend_page")
    public static final C2Scene FEED_RECOMMEND_PAGE;

    @SerializedName("homepage_discovery")
    public static final C2Scene HOMEPAGE_DISCOVERY;

    @SerializedName("homepage_hangout")
    public static final C2Scene HOMEPAGE_HANGOUT;

    @SerializedName("homepage_search_home")
    public static final C2Scene HOMEPAGE_HUBBLE;

    @SerializedName("homepage_mediumvideo")
    public static final C2Scene HOMEPAGE_MEDIUM_VIDEO;

    @SerializedName("homepage_square")
    public static final C2Scene HOMEPAGE_SQUARE;

    @SerializedName("homepage_video_hotsoon")
    public static final C2Scene HOMEPAGE_VIDEO_HOTSOON;

    @SerializedName("interest_square")
    public static final C2Scene INTEREST_SQUARE;

    @SerializedName("legou_discovery_goods")
    public static final C2Scene LEGOU_DISCOVERY_GOODS;

    @SerializedName("legou_interest_collection_list")
    public static final C2Scene LEGOU_GRASS_LIST_PANEL;

    @SerializedName("none")
    public static final C2Scene NONE;

    @SerializedName("search_middle_page")
    public static final C2Scene SEARCH_MIDDLE_PAGE;
    public final String value;

    public static EnumEntries<C2Scene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static C2Scene[] values() {
        return (C2Scene[]) $VALUES.clone();
    }

    static {
        C2Scene c2Scene = new C2Scene("HOMEPAGE_HANGOUT", 0, "homepage_hangout");
        HOMEPAGE_HANGOUT = c2Scene;
        C2Scene c2Scene2 = new C2Scene("HOMEPAGE_SQUARE", 1, "homepage_square");
        HOMEPAGE_SQUARE = c2Scene2;
        C2Scene c2Scene3 = new C2Scene("HOMEPAGE_VIDEO_HOTSOON", 2, "homepage_video_hotsoon");
        HOMEPAGE_VIDEO_HOTSOON = c2Scene3;
        C2Scene c2Scene4 = new C2Scene("FEED_RECOMMEND_PAGE", 3, "recommend_page");
        FEED_RECOMMEND_PAGE = c2Scene4;
        C2Scene c2Scene5 = new C2Scene("HOMEPAGE_MEDIUM_VIDEO", 4, "homepage_mediumvideo");
        HOMEPAGE_MEDIUM_VIDEO = c2Scene5;
        C2Scene c2Scene6 = new C2Scene("HOMEPAGE_HUBBLE", 5, "homepage_search_home");
        HOMEPAGE_HUBBLE = c2Scene6;
        C2Scene c2Scene7 = new C2Scene("SEARCH_MIDDLE_PAGE", 6, "search_middle_page");
        SEARCH_MIDDLE_PAGE = c2Scene7;
        C2Scene c2Scene8 = new C2Scene("LEGOU_GRASS_LIST_PANEL", 7, "legou_interest_collection_list");
        LEGOU_GRASS_LIST_PANEL = c2Scene8;
        C2Scene c2Scene9 = new C2Scene("HOMEPAGE_DISCOVERY", 8, "homepage_discovery");
        HOMEPAGE_DISCOVERY = c2Scene9;
        C2Scene c2Scene10 = new C2Scene("LEGOU_DISCOVERY_GOODS", 9, "legou_discovery_goods");
        LEGOU_DISCOVERY_GOODS = c2Scene10;
        C2Scene c2Scene11 = new C2Scene("INTEREST_SQUARE", 10, "interest_square");
        INTEREST_SQUARE = c2Scene11;
        C2Scene c2Scene12 = new C2Scene("NONE", 11, "none");
        NONE = c2Scene12;
        C2Scene[] c2SceneArr = {c2Scene, c2Scene2, c2Scene3, c2Scene4, c2Scene5, c2Scene6, c2Scene7, c2Scene8, c2Scene9, c2Scene10, c2Scene11, c2Scene12};
        $VALUES = c2SceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2SceneArr);
    }

    public static C2Scene valueOf(String str) {
        return (C2Scene) Enum.valueOf(C2Scene.class, str);
    }

    public C2Scene(String str, int i, String str2) {
        this.value = str2;
    }
}
