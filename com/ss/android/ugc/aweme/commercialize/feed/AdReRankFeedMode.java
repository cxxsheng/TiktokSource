package com.ss.android.ugc.aweme.commercialize.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class AdReRankFeedMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdReRankFeedMode[] $VALUES;
    public static final AdReRankFeedMode RECOMMEND_FEED;
    public static final AdReRankFeedMode VIDEO_IN_FEED;
    public static final AdReRankFeedMode VIDEO_OUT_FEED;
    public static final AdReRankFeedMode WEBCAST_FEED;
    public final int mode;

    public static EnumEntries<AdReRankFeedMode> getEntries() {
        return $ENTRIES;
    }

    public final int getMode() {
        return this.mode;
    }

    public static AdReRankFeedMode[] values() {
        return (AdReRankFeedMode[]) $VALUES.clone();
    }

    static {
        AdReRankFeedMode adReRankFeedMode = new AdReRankFeedMode("RECOMMEND_FEED", 0, 1);
        RECOMMEND_FEED = adReRankFeedMode;
        AdReRankFeedMode adReRankFeedMode2 = new AdReRankFeedMode("VIDEO_OUT_FEED", 1, 2);
        VIDEO_OUT_FEED = adReRankFeedMode2;
        AdReRankFeedMode adReRankFeedMode3 = new AdReRankFeedMode("VIDEO_IN_FEED", 2, 3);
        VIDEO_IN_FEED = adReRankFeedMode3;
        AdReRankFeedMode adReRankFeedMode4 = new AdReRankFeedMode("WEBCAST_FEED", 3, 4);
        WEBCAST_FEED = adReRankFeedMode4;
        AdReRankFeedMode[] adReRankFeedModeArr = {adReRankFeedMode, adReRankFeedMode2, adReRankFeedMode3, adReRankFeedMode4};
        $VALUES = adReRankFeedModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(adReRankFeedModeArr);
    }

    public static AdReRankFeedMode valueOf(String str) {
        return (AdReRankFeedMode) Enum.valueOf(AdReRankFeedMode.class, str);
    }

    public AdReRankFeedMode(String str, int i, int i2) {
        this.mode = i2;
    }
}
