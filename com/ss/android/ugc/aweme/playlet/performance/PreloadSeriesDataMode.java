package com.ss.android.ugc.aweme.playlet.performance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class PreloadSeriesDataMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadSeriesDataMode[] $VALUES;
    public static final PreloadSeriesDataMode DETAIL_PAGE;
    public static final PreloadSeriesDataMode NONE;
    public static final PreloadSeriesDataMode USE_CACHE;
    public static final PreloadSeriesDataMode USE_PRELOAD_CACHE;
    public final int value;

    public static EnumEntries<PreloadSeriesDataMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PreloadSeriesDataMode[] values() {
        return (PreloadSeriesDataMode[]) $VALUES.clone();
    }

    static {
        PreloadSeriesDataMode preloadSeriesDataMode = new PreloadSeriesDataMode("NONE", 0, 0);
        NONE = preloadSeriesDataMode;
        PreloadSeriesDataMode preloadSeriesDataMode2 = new PreloadSeriesDataMode("DETAIL_PAGE", 1, 1);
        DETAIL_PAGE = preloadSeriesDataMode2;
        PreloadSeriesDataMode preloadSeriesDataMode3 = new PreloadSeriesDataMode("USE_CACHE", 2, 2);
        USE_CACHE = preloadSeriesDataMode3;
        PreloadSeriesDataMode preloadSeriesDataMode4 = new PreloadSeriesDataMode("USE_PRELOAD_CACHE", 3, 3);
        USE_PRELOAD_CACHE = preloadSeriesDataMode4;
        PreloadSeriesDataMode[] preloadSeriesDataModeArr = {preloadSeriesDataMode, preloadSeriesDataMode2, preloadSeriesDataMode3, preloadSeriesDataMode4};
        $VALUES = preloadSeriesDataModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadSeriesDataModeArr);
    }

    public static PreloadSeriesDataMode valueOf(String str) {
        return (PreloadSeriesDataMode) Enum.valueOf(PreloadSeriesDataMode.class, str);
    }

    public PreloadSeriesDataMode(String str, int i, int i2) {
        this.value = i2;
    }
}
