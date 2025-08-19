package com.ss.android.ugc.aweme.feed.quick;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class QEntry {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QEntry[] $VALUES;
    public static final QEntry COCREATORS;
    public static final QEntry COMBINE_BOTTOM_BAR_AND_ACTION_BUTTON;
    public static final QEntry COMMENT_DESC_BAR_GROUP;
    public static final QEntry COMMENT_DESC_COMMENT_ROOT;
    public static final QEntry COMMENT_DESC_DIVIDER;
    public static final QEntry COMMENT_DESC_FEED_ROOT;
    public static final QEntry COMMENT_DESC_HEADER;
    public static final QEntry COMMENT_DESC_POI_GROUP;
    public static final QEntry COMMENT_DESC_TEXT;
    public static final QEntry ENTRY_ACTION_BUTTON;
    public static final QEntry ENTRY_ANCHOR;
    public static final QEntry ENTRY_ANCHOR_ROOT;
    public static final QEntry ENTRY_BOTTOM_BAR;
    public static final QEntry ENTRY_FAST_SPEED_PROGRESS_BAR;
    public static final QEntry ENTRY_MUSIC_COVER;
    public static final QEntry FEED_LEFT_CLEAR_AREA;
    public static final QEntry LAYER_FEED_PLAYER_CTRL;
    public static final QEntry LAYER_MASK_ANCHOR;
    public static final QEntry LAYER_MASK_BOTTOM;
    public static final QEntry LAYER_MASK_BOTTOM_BAR;
    public static final QEntry LAYER_MASK_DESC_CONTENT;
    public static final QEntry LAYER_MASK_ROOT;
    public static final QEntry LAYER_MASK_VIEW_PAGER;
    public static final QEntry RELATED_VIDEO_ANCHOR;
    public static final QEntry RELATED_VIDEO_BOTTOM_BAR;

    public static EnumEntries<QEntry> getEntries() {
        return $ENTRIES;
    }

    public static QEntry[] values() {
        return (QEntry[]) $VALUES.clone();
    }

    static {
        QEntry qEntry = new QEntry("ENTRY_BOTTOM_BAR", 0);
        ENTRY_BOTTOM_BAR = qEntry;
        QEntry qEntry2 = new QEntry("ENTRY_ACTION_BUTTON", 1);
        ENTRY_ACTION_BUTTON = qEntry2;
        QEntry qEntry3 = new QEntry("COMBINE_BOTTOM_BAR_AND_ACTION_BUTTON", 2);
        COMBINE_BOTTOM_BAR_AND_ACTION_BUTTON = qEntry3;
        QEntry qEntry4 = new QEntry("ENTRY_ANCHOR", 3);
        ENTRY_ANCHOR = qEntry4;
        QEntry qEntry5 = new QEntry("ENTRY_ANCHOR_ROOT", 4);
        ENTRY_ANCHOR_ROOT = qEntry5;
        QEntry qEntry6 = new QEntry("ENTRY_MUSIC_COVER", 5);
        ENTRY_MUSIC_COVER = qEntry6;
        QEntry qEntry7 = new QEntry("ENTRY_FAST_SPEED_PROGRESS_BAR", 6);
        ENTRY_FAST_SPEED_PROGRESS_BAR = qEntry7;
        QEntry qEntry8 = new QEntry("COMMENT_DESC_COMMENT_ROOT", 7);
        COMMENT_DESC_COMMENT_ROOT = qEntry8;
        QEntry qEntry9 = new QEntry("COMMENT_DESC_FEED_ROOT", 8);
        COMMENT_DESC_FEED_ROOT = qEntry9;
        QEntry qEntry10 = new QEntry("COMMENT_DESC_BAR_GROUP", 9);
        COMMENT_DESC_BAR_GROUP = qEntry10;
        QEntry qEntry11 = new QEntry("COMMENT_DESC_HEADER", 10);
        COMMENT_DESC_HEADER = qEntry11;
        QEntry qEntry12 = new QEntry("COMMENT_DESC_POI_GROUP", 11);
        COMMENT_DESC_POI_GROUP = qEntry12;
        QEntry qEntry13 = new QEntry("COMMENT_DESC_TEXT", 12);
        COMMENT_DESC_TEXT = qEntry13;
        QEntry qEntry14 = new QEntry("COMMENT_DESC_DIVIDER", 13);
        COMMENT_DESC_DIVIDER = qEntry14;
        QEntry qEntry15 = new QEntry("LAYER_MASK_VIEW_PAGER", 14);
        LAYER_MASK_VIEW_PAGER = qEntry15;
        QEntry qEntry16 = new QEntry("LAYER_MASK_ROOT", 15);
        LAYER_MASK_ROOT = qEntry16;
        QEntry qEntry17 = new QEntry("LAYER_MASK_BOTTOM", 16);
        LAYER_MASK_BOTTOM = qEntry17;
        QEntry qEntry18 = new QEntry("LAYER_MASK_DESC_CONTENT", 17);
        LAYER_MASK_DESC_CONTENT = qEntry18;
        QEntry qEntry19 = new QEntry("LAYER_MASK_BOTTOM_BAR", 18);
        LAYER_MASK_BOTTOM_BAR = qEntry19;
        QEntry qEntry20 = new QEntry("LAYER_MASK_ANCHOR", 19);
        LAYER_MASK_ANCHOR = qEntry20;
        QEntry qEntry21 = new QEntry("COCREATORS", 20);
        COCREATORS = qEntry21;
        QEntry qEntry22 = new QEntry("RELATED_VIDEO_BOTTOM_BAR", 21);
        RELATED_VIDEO_BOTTOM_BAR = qEntry22;
        QEntry qEntry23 = new QEntry("RELATED_VIDEO_ANCHOR", 22);
        RELATED_VIDEO_ANCHOR = qEntry23;
        QEntry qEntry24 = new QEntry("LAYER_FEED_PLAYER_CTRL", 23);
        LAYER_FEED_PLAYER_CTRL = qEntry24;
        QEntry qEntry25 = new QEntry("FEED_LEFT_CLEAR_AREA", 24);
        FEED_LEFT_CLEAR_AREA = qEntry25;
        QEntry[] qEntryArr = {qEntry, qEntry2, qEntry3, qEntry4, qEntry5, qEntry6, qEntry7, qEntry8, qEntry9, qEntry10, qEntry11, qEntry12, qEntry13, qEntry14, qEntry15, qEntry16, qEntry17, qEntry18, qEntry19, qEntry20, qEntry21, qEntry22, qEntry23, qEntry24, qEntry25};
        $VALUES = qEntryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qEntryArr);
    }

    public static QEntry valueOf(String str) {
        return (QEntry) Enum.valueOf(QEntry.class, str);
    }

    public QEntry(String str, int i) {
    }
}
