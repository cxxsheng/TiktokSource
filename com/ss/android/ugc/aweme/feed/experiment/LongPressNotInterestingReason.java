package com.ss.android.ugc.aweme.feed.experiment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class LongPressNotInterestingReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LongPressNotInterestingReason[] $VALUES;
    public static final LongPressNotInterestingReason DISLIKE_AUTHOR_IN_MENU;
    public static final LongPressNotInterestingReason DISLIKE_AUTHOR_IN_PLACE;
    public static final LongPressNotInterestingReason DISLIKE_CURRENT_LIVE;
    public static final LongPressNotInterestingReason DISLIKE_DEFAULT;
    public static final LongPressNotInterestingReason DISLIKE_DISLIKE_IN_MENU;
    public static final LongPressNotInterestingReason DISLIKE_DISLIKE_IN_PLACE;
    public static final LongPressNotInterestingReason DISLIKE_DISLIKE_LIVE_IN_MENU;
    public static final LongPressNotInterestingReason DISLIKE_DISLIKE_LIVE_IN_PLACE;
    public static final LongPressNotInterestingReason DISLIKE_GENERAL;
    public static final LongPressNotInterestingReason DISLIKE_LIVE;
    public static final LongPressNotInterestingReason DISLIKE_LIVE_ANCHOR;
    public static final LongPressNotInterestingReason DISLIKE_LIVE_AUTHOR_IN_MENU;
    public static final LongPressNotInterestingReason DISLIKE_LIVE_AUTHOR_IN_PLACE;
    public static final LongPressNotInterestingReason DISLIKE_LIVE_CONTENT;
    public static final LongPressNotInterestingReason DISLIKE_LIVE_CONTENT_IN_MENU;
    public static final LongPressNotInterestingReason DISLIKE_LIVE_CONTENT_IN_PLACE;
    public static final LongPressNotInterestingReason DISLIKE_MUSIC_IN_MENU;
    public static final LongPressNotInterestingReason DISLIKE_MUSIC_IN_PLACE;
    public static final LongPressNotInterestingReason DISLIKE_NO_REASON_IN_MENU;
    public static final LongPressNotInterestingReason DISLIKE_REDUCE_LIVE_IN_MENU;
    public static final LongPressNotInterestingReason DISLIKE_REDUCE_LIVE_IN_PLACE;
    public static final LongPressNotInterestingReason DISLIKE_TAG_IN_MENU;
    public static final LongPressNotInterestingReason DISLIKE_TAG_IN_PLACE;
    public final String content;
    public final int requestParam;

    public static EnumEntries<LongPressNotInterestingReason> getEntries() {
        return $ENTRIES;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getRequestParam() {
        return this.requestParam;
    }

    public static LongPressNotInterestingReason[] values() {
        return (LongPressNotInterestingReason[]) $VALUES.clone();
    }

    static {
        LongPressNotInterestingReason longPressNotInterestingReason = new LongPressNotInterestingReason("DISLIKE_CURRENT_LIVE", 0, 1, "dislike_current_live");
        DISLIKE_CURRENT_LIVE = longPressNotInterestingReason;
        LongPressNotInterestingReason longPressNotInterestingReason2 = new LongPressNotInterestingReason("DISLIKE_LIVE_CONTENT", 1, 1, "dislike_content");
        DISLIKE_LIVE_CONTENT = longPressNotInterestingReason2;
        LongPressNotInterestingReason longPressNotInterestingReason3 = new LongPressNotInterestingReason("DISLIKE_LIVE_ANCHOR", 2, 2, "dislike_anchor");
        DISLIKE_LIVE_ANCHOR = longPressNotInterestingReason3;
        LongPressNotInterestingReason longPressNotInterestingReason4 = new LongPressNotInterestingReason("DISLIKE_LIVE", 3, 3, "dislike_live");
        DISLIKE_LIVE = longPressNotInterestingReason4;
        LongPressNotInterestingReason longPressNotInterestingReason5 = new LongPressNotInterestingReason("DISLIKE_DISLIKE_IN_PLACE", 4, 4, "dislike_dislike_in_place");
        DISLIKE_DISLIKE_IN_PLACE = longPressNotInterestingReason5;
        LongPressNotInterestingReason longPressNotInterestingReason6 = new LongPressNotInterestingReason("DISLIKE_AUTHOR_IN_PLACE", 5, 5, "dislike_author_in_place");
        DISLIKE_AUTHOR_IN_PLACE = longPressNotInterestingReason6;
        LongPressNotInterestingReason longPressNotInterestingReason7 = new LongPressNotInterestingReason("DISLIKE_MUSIC_IN_PLACE", 6, 6, "dislike_music_in_place");
        DISLIKE_MUSIC_IN_PLACE = longPressNotInterestingReason7;
        LongPressNotInterestingReason longPressNotInterestingReason8 = new LongPressNotInterestingReason("DISLIKE_TAG_IN_PLACE", 7, 7, "dislike_tag_in_place");
        DISLIKE_TAG_IN_PLACE = longPressNotInterestingReason8;
        LongPressNotInterestingReason longPressNotInterestingReason9 = new LongPressNotInterestingReason("DISLIKE_DISLIKE_IN_MENU", 8, 8, "dislike_dislike_in_menu");
        DISLIKE_DISLIKE_IN_MENU = longPressNotInterestingReason9;
        LongPressNotInterestingReason longPressNotInterestingReason10 = new LongPressNotInterestingReason("DISLIKE_AUTHOR_IN_MENU", 9, 9, "dislike_author_in_menu");
        DISLIKE_AUTHOR_IN_MENU = longPressNotInterestingReason10;
        LongPressNotInterestingReason longPressNotInterestingReason11 = new LongPressNotInterestingReason("DISLIKE_MUSIC_IN_MENU", 10, 10, "dislike_music_in_menu");
        DISLIKE_MUSIC_IN_MENU = longPressNotInterestingReason11;
        LongPressNotInterestingReason longPressNotInterestingReason12 = new LongPressNotInterestingReason("DISLIKE_TAG_IN_MENU", 11, 11, "dislike_tag_in_menu");
        DISLIKE_TAG_IN_MENU = longPressNotInterestingReason12;
        LongPressNotInterestingReason longPressNotInterestingReason13 = new LongPressNotInterestingReason("DISLIKE_DISLIKE_LIVE_IN_PLACE", 12, 12, "dislike_dislike_live_in_place");
        DISLIKE_DISLIKE_LIVE_IN_PLACE = longPressNotInterestingReason13;
        LongPressNotInterestingReason longPressNotInterestingReason14 = new LongPressNotInterestingReason("DISLIKE_LIVE_AUTHOR_IN_PLACE", 13, 13, "dislike_live_author_in_place");
        DISLIKE_LIVE_AUTHOR_IN_PLACE = longPressNotInterestingReason14;
        LongPressNotInterestingReason longPressNotInterestingReason15 = new LongPressNotInterestingReason("DISLIKE_LIVE_CONTENT_IN_PLACE", 14, 14, "dislike_live_content_in_place");
        DISLIKE_LIVE_CONTENT_IN_PLACE = longPressNotInterestingReason15;
        LongPressNotInterestingReason longPressNotInterestingReason16 = new LongPressNotInterestingReason("DISLIKE_REDUCE_LIVE_IN_PLACE", 15, 15, "dislike_reduce_live_in_place");
        DISLIKE_REDUCE_LIVE_IN_PLACE = longPressNotInterestingReason16;
        LongPressNotInterestingReason longPressNotInterestingReason17 = new LongPressNotInterestingReason("DISLIKE_DISLIKE_LIVE_IN_MENU", 16, 16, "dislike_dislike_live_in_menu");
        DISLIKE_DISLIKE_LIVE_IN_MENU = longPressNotInterestingReason17;
        LongPressNotInterestingReason longPressNotInterestingReason18 = new LongPressNotInterestingReason("DISLIKE_LIVE_AUTHOR_IN_MENU", 17, 17, "dislike_live_author_in_menu");
        DISLIKE_LIVE_AUTHOR_IN_MENU = longPressNotInterestingReason18;
        LongPressNotInterestingReason longPressNotInterestingReason19 = new LongPressNotInterestingReason("DISLIKE_LIVE_CONTENT_IN_MENU", 18, 18, "dislike_live_content_in_menu");
        DISLIKE_LIVE_CONTENT_IN_MENU = longPressNotInterestingReason19;
        LongPressNotInterestingReason longPressNotInterestingReason20 = new LongPressNotInterestingReason("DISLIKE_REDUCE_LIVE_IN_MENU", 19, 19, "dislike_reduce_live_in_menu");
        DISLIKE_REDUCE_LIVE_IN_MENU = longPressNotInterestingReason20;
        LongPressNotInterestingReason longPressNotInterestingReason21 = new LongPressNotInterestingReason("DISLIKE_NO_REASON_IN_MENU", 20, 16, "dislike_no_reason");
        DISLIKE_NO_REASON_IN_MENU = longPressNotInterestingReason21;
        LongPressNotInterestingReason longPressNotInterestingReason22 = new LongPressNotInterestingReason("DISLIKE_DEFAULT", 21, 17, "dislike_default");
        DISLIKE_DEFAULT = longPressNotInterestingReason22;
        LongPressNotInterestingReason longPressNotInterestingReason23 = new LongPressNotInterestingReason("DISLIKE_GENERAL", 22, 18, "dislike_general");
        DISLIKE_GENERAL = longPressNotInterestingReason23;
        LongPressNotInterestingReason[] longPressNotInterestingReasonArr = {longPressNotInterestingReason, longPressNotInterestingReason2, longPressNotInterestingReason3, longPressNotInterestingReason4, longPressNotInterestingReason5, longPressNotInterestingReason6, longPressNotInterestingReason7, longPressNotInterestingReason8, longPressNotInterestingReason9, longPressNotInterestingReason10, longPressNotInterestingReason11, longPressNotInterestingReason12, longPressNotInterestingReason13, longPressNotInterestingReason14, longPressNotInterestingReason15, longPressNotInterestingReason16, longPressNotInterestingReason17, longPressNotInterestingReason18, longPressNotInterestingReason19, longPressNotInterestingReason20, longPressNotInterestingReason21, longPressNotInterestingReason22, longPressNotInterestingReason23};
        $VALUES = longPressNotInterestingReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(longPressNotInterestingReasonArr);
    }

    public static LongPressNotInterestingReason valueOf(String str) {
        return (LongPressNotInterestingReason) Enum.valueOf(LongPressNotInterestingReason.class, str);
    }

    public LongPressNotInterestingReason(String str, int i, int i2, String str2) {
        this.requestParam = i2;
        this.content = str2;
    }
}
