package com.ss.android.ugc.aweme.feed.chapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ChapterTagPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChapterTagPosition[] $VALUES;
    public static final ChapterTagPosition DESC_PRE;
    public static final ChapterTagPosition NICKNAME_SUF;

    public static EnumEntries<ChapterTagPosition> getEntries() {
        return $ENTRIES;
    }

    public static ChapterTagPosition[] values() {
        return (ChapterTagPosition[]) $VALUES.clone();
    }

    static {
        ChapterTagPosition chapterTagPosition = new ChapterTagPosition("NICKNAME_SUF", 0);
        NICKNAME_SUF = chapterTagPosition;
        ChapterTagPosition chapterTagPosition2 = new ChapterTagPosition("DESC_PRE", 1);
        DESC_PRE = chapterTagPosition2;
        ChapterTagPosition[] chapterTagPositionArr = {chapterTagPosition, chapterTagPosition2};
        $VALUES = chapterTagPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chapterTagPositionArr);
    }

    public static ChapterTagPosition valueOf(String str) {
        return (ChapterTagPosition) Enum.valueOf(ChapterTagPosition.class, str);
    }

    public ChapterTagPosition(String str, int i) {
    }
}
