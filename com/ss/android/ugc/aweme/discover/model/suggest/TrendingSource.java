package com.ss.android.ugc.aweme.discover.model.suggest;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class TrendingSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrendingSource[] $VALUES;
    public static final TrendingSource CLICK_VIDEO_BACK;
    public static final TrendingSource VIDEO_AUTOPLAY;
    public final String key;

    public static EnumEntries<TrendingSource> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static TrendingSource[] values() {
        return (TrendingSource[]) $VALUES.clone();
    }

    static {
        TrendingSource trendingSource = new TrendingSource("CLICK_VIDEO_BACK", 0, "click_video_back");
        CLICK_VIDEO_BACK = trendingSource;
        TrendingSource trendingSource2 = new TrendingSource("VIDEO_AUTOPLAY", 1, "video_autoplay");
        VIDEO_AUTOPLAY = trendingSource2;
        TrendingSource[] trendingSourceArr = {trendingSource, trendingSource2};
        $VALUES = trendingSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trendingSourceArr);
    }

    public static TrendingSource valueOf(String str) {
        return (TrendingSource) Enum.valueOf(TrendingSource.class, str);
    }

    public TrendingSource(String str, int i, String str2) {
        this.key = str2;
    }
}
