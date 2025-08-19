package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LyricViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LyricViewType[] $VALUES;
    public static final LyricViewType BOTTOM_PLACEHOLDER_VIEW;
    public static final LyricViewType LYRIC_VIEW;
    public static final LyricViewType TOP_PLACEHOLDER_VIEW;

    public static EnumEntries<LyricViewType> getEntries() {
        return $ENTRIES;
    }

    public static LyricViewType[] values() {
        return (LyricViewType[]) $VALUES.clone();
    }

    static {
        LyricViewType lyricViewType = new LyricViewType("TOP_PLACEHOLDER_VIEW", 0);
        TOP_PLACEHOLDER_VIEW = lyricViewType;
        LyricViewType lyricViewType2 = new LyricViewType("LYRIC_VIEW", 1);
        LYRIC_VIEW = lyricViewType2;
        LyricViewType lyricViewType3 = new LyricViewType("BOTTOM_PLACEHOLDER_VIEW", 2);
        BOTTOM_PLACEHOLDER_VIEW = lyricViewType3;
        LyricViewType[] lyricViewTypeArr = {lyricViewType, lyricViewType2, lyricViewType3};
        $VALUES = lyricViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lyricViewTypeArr);
    }

    public static LyricViewType valueOf(String str) {
        return (LyricViewType) Enum.valueOf(LyricViewType.class, str);
    }

    public LyricViewType(String str, int i) {
    }
}
