package com.bytedance.android.livesdk.vscore_api.paid;

import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class PaidSceneViewEntry {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PaidSceneViewEntry[] $VALUES;
    public static final PaidSceneViewEntry ANCHOR;
    public static final PaidSceneViewEntry FEED_PREVIEW;
    public static final PaidSceneViewEntry GENERAL_SEARCH;
    public static final PaidSceneViewEntry IM;
    public static final PaidSceneViewEntry IN_ROOM;
    public static final PaidSceneViewEntry LVIDEO_THEATER;
    public static final PaidSceneViewEntry LYNX;
    public static final PaidSceneViewEntry ML_VIDEO;
    public static final PaidSceneViewEntry PROFILE_CARD;
    public static final PaidSceneViewEntry REPLAY_IN_ROOM;
    public static final PaidSceneViewEntry REPLAY_LVIDEO_THEATER;
    public static final PaidSceneViewEntry REPLAY_LYNX_VIEW;
    public static final PaidSceneViewEntry REPLAY_ML_VIDEO;
    public static final PaidSceneViewEntry REPLAY_SEARCH;
    public static final PaidSceneViewEntry SEARCH_LIVE;
    public static final PaidSceneViewEntry UNKNOWN;
    public final String desc;

    public static EnumEntries<PaidSceneViewEntry> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final boolean isAnchor() {
        if (this == ANCHOR) {
            return true;
        }
        return false;
    }

    public static PaidSceneViewEntry[] values() {
        return (PaidSceneViewEntry[]) $VALUES.clone();
    }

    public final boolean isInRoom() {
        if (this != IN_ROOM && this != REPLAY_IN_ROOM) {
            return false;
        }
        return true;
    }

    public final boolean isSearchLive() {
        if (this != GENERAL_SEARCH && this != SEARCH_LIVE) {
            return false;
        }
        return true;
    }

    public final boolean isReplay() {
        return ArraysKt___ArraysKt.contains(new PaidSceneViewEntry[]{REPLAY_IN_ROOM, REPLAY_SEARCH, REPLAY_ML_VIDEO, REPLAY_LVIDEO_THEATER, REPLAY_LYNX_VIEW}, this);
    }

    public final boolean isPreview() {
        return ArraysKt___ArraysKt.contains(new PaidSceneViewEntry[]{FEED_PREVIEW, IM, PROFILE_CARD, GENERAL_SEARCH, SEARCH_LIVE, ML_VIDEO, LYNX, LVIDEO_THEATER, REPLAY_SEARCH, REPLAY_ML_VIDEO, REPLAY_LVIDEO_THEATER, REPLAY_LYNX_VIEW}, this);
    }

    static {
        PaidSceneViewEntry paidSceneViewEntry = new PaidSceneViewEntry("UNKNOWN", 0, "未知");
        UNKNOWN = paidSceneViewEntry;
        PaidSceneViewEntry paidSceneViewEntry2 = new PaidSceneViewEntry("IN_ROOM", 1, "房间内");
        IN_ROOM = paidSceneViewEntry2;
        PaidSceneViewEntry paidSceneViewEntry3 = new PaidSceneViewEntry("FEED_PREVIEW", 2, "feed预览流");
        FEED_PREVIEW = paidSceneViewEntry3;
        PaidSceneViewEntry paidSceneViewEntry4 = new PaidSceneViewEntry("IM", 3, "IM分享");
        IM = paidSceneViewEntry4;
        PaidSceneViewEntry paidSceneViewEntry5 = new PaidSceneViewEntry("PROFILE_CARD", 4, "个人页大卡");
        PROFILE_CARD = paidSceneViewEntry5;
        PaidSceneViewEntry paidSceneViewEntry6 = new PaidSceneViewEntry("GENERAL_SEARCH", 5, "综搜");
        GENERAL_SEARCH = paidSceneViewEntry6;
        PaidSceneViewEntry paidSceneViewEntry7 = new PaidSceneViewEntry("SEARCH_LIVE", 6, "垂搜直播tab");
        SEARCH_LIVE = paidSceneViewEntry7;
        PaidSceneViewEntry paidSceneViewEntry8 = new PaidSceneViewEntry("ML_VIDEO", 7, "长视频tab");
        ML_VIDEO = paidSceneViewEntry8;
        PaidSceneViewEntry paidSceneViewEntry9 = new PaidSceneViewEntry("LVIDEO_THEATER", 8, "放映厅");
        LVIDEO_THEATER = paidSceneViewEntry9;
        PaidSceneViewEntry paidSceneViewEntry10 = new PaidSceneViewEntry("ANCHOR", 9, "主播付费开播");
        ANCHOR = paidSceneViewEntry10;
        PaidSceneViewEntry paidSceneViewEntry11 = new PaidSceneViewEntry("LYNX", 10, "直播播放器lynx组件");
        LYNX = paidSceneViewEntry11;
        PaidSceneViewEntry paidSceneViewEntry12 = new PaidSceneViewEntry("REPLAY_IN_ROOM", 11, "回放房间内");
        REPLAY_IN_ROOM = paidSceneViewEntry12;
        PaidSceneViewEntry paidSceneViewEntry13 = new PaidSceneViewEntry("REPLAY_SEARCH", 12, "回放搜索");
        REPLAY_SEARCH = paidSceneViewEntry13;
        PaidSceneViewEntry paidSceneViewEntry14 = new PaidSceneViewEntry("REPLAY_ML_VIDEO", 13, "回放长视频tab");
        REPLAY_ML_VIDEO = paidSceneViewEntry14;
        PaidSceneViewEntry paidSceneViewEntry15 = new PaidSceneViewEntry("REPLAY_LVIDEO_THEATER", 14, "回放放映厅");
        REPLAY_LVIDEO_THEATER = paidSceneViewEntry15;
        PaidSceneViewEntry paidSceneViewEntry16 = new PaidSceneViewEntry("REPLAY_LYNX_VIEW", 15, "回放Lynx View");
        REPLAY_LYNX_VIEW = paidSceneViewEntry16;
        PaidSceneViewEntry[] paidSceneViewEntryArr = {paidSceneViewEntry, paidSceneViewEntry2, paidSceneViewEntry3, paidSceneViewEntry4, paidSceneViewEntry5, paidSceneViewEntry6, paidSceneViewEntry7, paidSceneViewEntry8, paidSceneViewEntry9, paidSceneViewEntry10, paidSceneViewEntry11, paidSceneViewEntry12, paidSceneViewEntry13, paidSceneViewEntry14, paidSceneViewEntry15, paidSceneViewEntry16};
        $VALUES = paidSceneViewEntryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paidSceneViewEntryArr);
    }

    public static PaidSceneViewEntry valueOf(String str) {
        return (PaidSceneViewEntry) Enum.valueOf(PaidSceneViewEntry.class, str);
    }

    public PaidSceneViewEntry(String str, int i, String str2) {
        this.desc = str2;
    }
}
