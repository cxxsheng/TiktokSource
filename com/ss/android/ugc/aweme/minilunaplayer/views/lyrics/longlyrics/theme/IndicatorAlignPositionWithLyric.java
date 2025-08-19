package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class IndicatorAlignPositionWithLyric {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IndicatorAlignPositionWithLyric[] $VALUES;
    public static final IndicatorAlignPositionWithLyric CENTER_VERTICAL;
    public static final IndicatorAlignPositionWithLyric TOP;
    public final String value;

    public static EnumEntries<IndicatorAlignPositionWithLyric> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static IndicatorAlignPositionWithLyric[] values() {
        return (IndicatorAlignPositionWithLyric[]) $VALUES.clone();
    }

    static {
        IndicatorAlignPositionWithLyric indicatorAlignPositionWithLyric = new IndicatorAlignPositionWithLyric("TOP", 0, "top");
        TOP = indicatorAlignPositionWithLyric;
        IndicatorAlignPositionWithLyric indicatorAlignPositionWithLyric2 = new IndicatorAlignPositionWithLyric("CENTER_VERTICAL", 1, "center_vertical");
        CENTER_VERTICAL = indicatorAlignPositionWithLyric2;
        IndicatorAlignPositionWithLyric[] indicatorAlignPositionWithLyricArr = {indicatorAlignPositionWithLyric, indicatorAlignPositionWithLyric2};
        $VALUES = indicatorAlignPositionWithLyricArr;
        $ENTRIES = EnumEntriesKt.enumEntries(indicatorAlignPositionWithLyricArr);
    }

    public static IndicatorAlignPositionWithLyric valueOf(String str) {
        return (IndicatorAlignPositionWithLyric) Enum.valueOf(IndicatorAlignPositionWithLyric.class, str);
    }

    public IndicatorAlignPositionWithLyric(String str, int i, String str2) {
        this.value = str2;
    }
}
