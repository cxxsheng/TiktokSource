package com.ss.android.ugc.aweme.ml.video.performance.image;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LVImageScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LVImageScene[] $VALUES;
    public static final LVImageScene FEED_EPISODE_LIST;
    public static final LVImageScene RELATED_EPISODE_LIST;
    public static final LVImageScene RELATED_FEED_COVER;
    public static final LVImageScene RELATED_SERIES_LIST;
    public static final LVImageScene THEATER_BANNER;
    public static final LVImageScene THEATER_FEED_COVER;
    public static final LVImageScene THEATER_FILTER_COVER;
    public static final LVImageScene THEATER_HISTORY;
    public static final LVImageScene THEATER_HOT;
    public static final LVImageScene THEATER_KING_KONG;
    public final String scene;

    public static EnumEntries<LVImageScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static LVImageScene[] values() {
        return (LVImageScene[]) $VALUES.clone();
    }

    static {
        LVImageScene lVImageScene = new LVImageScene("RELATED_FEED_COVER", 0, "related_feed_cover");
        RELATED_FEED_COVER = lVImageScene;
        LVImageScene lVImageScene2 = new LVImageScene("RELATED_EPISODE_LIST", 1, "related_episode_list");
        RELATED_EPISODE_LIST = lVImageScene2;
        LVImageScene lVImageScene3 = new LVImageScene("RELATED_SERIES_LIST", 2, "related_series_list");
        RELATED_SERIES_LIST = lVImageScene3;
        LVImageScene lVImageScene4 = new LVImageScene("THEATER_BANNER", 3, "theater_banner");
        THEATER_BANNER = lVImageScene4;
        LVImageScene lVImageScene5 = new LVImageScene("THEATER_KING_KONG", 4, "theater_king_kong");
        THEATER_KING_KONG = lVImageScene5;
        LVImageScene lVImageScene6 = new LVImageScene("THEATER_HISTORY", 5, "theater_history");
        THEATER_HISTORY = lVImageScene6;
        LVImageScene lVImageScene7 = new LVImageScene("THEATER_HOT", 6, "theater_hot");
        THEATER_HOT = lVImageScene7;
        LVImageScene lVImageScene8 = new LVImageScene("THEATER_FEED_COVER", 7, "theater_feed_cover");
        THEATER_FEED_COVER = lVImageScene8;
        LVImageScene lVImageScene9 = new LVImageScene("THEATER_FILTER_COVER", 8, "theater_filter_cover");
        THEATER_FILTER_COVER = lVImageScene9;
        LVImageScene lVImageScene10 = new LVImageScene("FEED_EPISODE_LIST", 9, "feed_episode_list");
        FEED_EPISODE_LIST = lVImageScene10;
        LVImageScene[] lVImageSceneArr = {lVImageScene, lVImageScene2, lVImageScene3, lVImageScene4, lVImageScene5, lVImageScene6, lVImageScene7, lVImageScene8, lVImageScene9, lVImageScene10};
        $VALUES = lVImageSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lVImageSceneArr);
    }

    public static LVImageScene valueOf(String str) {
        return (LVImageScene) Enum.valueOf(LVImageScene.class, str);
    }

    public LVImageScene(String str, int i, String str2) {
        this.scene = str2;
    }
}
