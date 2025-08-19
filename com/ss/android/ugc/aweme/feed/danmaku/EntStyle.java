package com.ss.android.ugc.aweme.feed.danmaku;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class EntStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntStyle[] $VALUES;
    public static final EntStyle Feed;
    public static final EntStyle FeedPlayerMode;
    public static final EntStyle Landscape;
    public static final EntStyle Related;
    public static final EntStyle Vertical;
    public static final EntStyle Vertical_JX1;
    public static final EntStyle Vertical_JX2;

    public static EnumEntries<EntStyle> getEntries() {
        return $ENTRIES;
    }

    public static EntStyle[] values() {
        return (EntStyle[]) $VALUES.clone();
    }

    static {
        EntStyle entStyle = new EntStyle("Feed", 0);
        Feed = entStyle;
        EntStyle entStyle2 = new EntStyle("Landscape", 1);
        Landscape = entStyle2;
        EntStyle entStyle3 = new EntStyle("Related", 2);
        Related = entStyle3;
        EntStyle entStyle4 = new EntStyle("Vertical", 3);
        Vertical = entStyle4;
        EntStyle entStyle5 = new EntStyle("Vertical_JX1", 4);
        Vertical_JX1 = entStyle5;
        EntStyle entStyle6 = new EntStyle("Vertical_JX2", 5);
        Vertical_JX2 = entStyle6;
        EntStyle entStyle7 = new EntStyle("FeedPlayerMode", 6);
        FeedPlayerMode = entStyle7;
        EntStyle[] entStyleArr = {entStyle, entStyle2, entStyle3, entStyle4, entStyle5, entStyle6, entStyle7};
        $VALUES = entStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entStyleArr);
    }

    public static EntStyle valueOf(String str) {
        return (EntStyle) Enum.valueOf(EntStyle.class, str);
    }

    public EntStyle(String str, int i) {
    }
}
