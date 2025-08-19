package com.ss.android.ugc.aweme.live.combine.roomenter.enterparam;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class EntranceTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntranceTag[] $VALUES;
    public static final EntranceTag TAG_DETAIL_SEARCH_CLICK;
    public static final EntranceTag TAG_DETAIL_SEARCH_DRAW;
    public static final EntranceTag TAG_FEED_EXTEND;
    public static final EntranceTag TAG_FEED_HEADER;
    public static final EntranceTag TAG_FEED_PREVIEW;
    public static final EntranceTag TAG_FOLLOW_SKYLIGHT;
    public static final EntranceTag TAG_HOMEPAGE_HUBBLE;
    public static final EntranceTag TAG_HOMEPAGE_SQUARE;
    public static final EntranceTag TAG_IM_LIST;
    public static final EntranceTag TAG_LIVE_CHANNEL_SKYLIGHT;
    public static final EntranceTag TAG_LIVE_MERGE;
    public static final EntranceTag TAG_PROFILE_HEADER;
    public static final EntranceTag TAG_PROFILE_RELATION_HEADER;
    public static final EntranceTag TAG_SEARCH_MIX_HEADER;
    public static final EntranceTag TAG_VIDEO_FEED_COVER_HEADER;

    public static EnumEntries<EntranceTag> getEntries() {
        return $ENTRIES;
    }

    public static EntranceTag[] values() {
        return (EntranceTag[]) $VALUES.clone();
    }

    static {
        EntranceTag entranceTag = new EntranceTag("TAG_FEED_PREVIEW", 0);
        TAG_FEED_PREVIEW = entranceTag;
        EntranceTag entranceTag2 = new EntranceTag("TAG_FEED_HEADER", 1);
        TAG_FEED_HEADER = entranceTag2;
        EntranceTag entranceTag3 = new EntranceTag("TAG_VIDEO_FEED_COVER_HEADER", 2);
        TAG_VIDEO_FEED_COVER_HEADER = entranceTag3;
        EntranceTag entranceTag4 = new EntranceTag("TAG_LIVE_MERGE", 3);
        TAG_LIVE_MERGE = entranceTag4;
        EntranceTag entranceTag5 = new EntranceTag("TAG_HOMEPAGE_SQUARE", 4);
        TAG_HOMEPAGE_SQUARE = entranceTag5;
        EntranceTag entranceTag6 = new EntranceTag("TAG_HOMEPAGE_HUBBLE", 5);
        TAG_HOMEPAGE_HUBBLE = entranceTag6;
        EntranceTag entranceTag7 = new EntranceTag("TAG_PROFILE_HEADER", 6);
        TAG_PROFILE_HEADER = entranceTag7;
        EntranceTag entranceTag8 = new EntranceTag("TAG_PROFILE_RELATION_HEADER", 7);
        TAG_PROFILE_RELATION_HEADER = entranceTag8;
        EntranceTag entranceTag9 = new EntranceTag("TAG_FOLLOW_SKYLIGHT", 8);
        TAG_FOLLOW_SKYLIGHT = entranceTag9;
        EntranceTag entranceTag10 = new EntranceTag("TAG_SEARCH_MIX_HEADER", 9);
        TAG_SEARCH_MIX_HEADER = entranceTag10;
        EntranceTag entranceTag11 = new EntranceTag("TAG_FEED_EXTEND", 10);
        TAG_FEED_EXTEND = entranceTag11;
        EntranceTag entranceTag12 = new EntranceTag("TAG_DETAIL_SEARCH_CLICK", 11);
        TAG_DETAIL_SEARCH_CLICK = entranceTag12;
        EntranceTag entranceTag13 = new EntranceTag("TAG_DETAIL_SEARCH_DRAW", 12);
        TAG_DETAIL_SEARCH_DRAW = entranceTag13;
        EntranceTag entranceTag14 = new EntranceTag("TAG_IM_LIST", 13);
        TAG_IM_LIST = entranceTag14;
        EntranceTag entranceTag15 = new EntranceTag("TAG_LIVE_CHANNEL_SKYLIGHT", 14);
        TAG_LIVE_CHANNEL_SKYLIGHT = entranceTag15;
        EntranceTag[] entranceTagArr = {entranceTag, entranceTag2, entranceTag3, entranceTag4, entranceTag5, entranceTag6, entranceTag7, entranceTag8, entranceTag9, entranceTag10, entranceTag11, entranceTag12, entranceTag13, entranceTag14, entranceTag15};
        $VALUES = entranceTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entranceTagArr);
    }

    public static EntranceTag valueOf(String str) {
        return (EntranceTag) Enum.valueOf(EntranceTag.class, str);
    }

    public EntranceTag(String str, int i) {
    }
}
