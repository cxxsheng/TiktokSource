package com.ss.android.ugc.aweme.search.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes49.dex */
public final class JankReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JankReason[] $VALUES;
    public static final JankReason BLOCK_FROM_LAST_FRAME;
    public static final JankReason CALLBACK_ON_PHOTO_SLIDE_PROGRESS_CHANGED;
    public static final JankReason CALLBACK_ON_VIDEO_FIRST_FRAME;
    public static final JankReason CARD_ATTACH;
    public static final JankReason CARD_BIND;
    public static final JankReason CARD_CACHE_WAIT;
    public static final JankReason CARD_CREATE;
    public static final JankReason CARD_MEASURE_LAYOUT;
    public static final JankReason CARD_PREFETCH;
    public static final JankReason CARD_RECYCLE;
    public static final JankReason LOAD_MORE;
    public static final JankReason LYNX_CARD_UPDATE;
    public static final JankReason LYNX_LIVE_CARD_BIND;
    public static final JankReason MULTI_FACTOR;
    public static final JankReason PAGE_MEASURE_LAYOUT;
    public static final JankReason PAUSE_VIDEO;
    public static final JankReason PLAY_VIDEO;
    public static final JankReason RV_SCROLL;
    public static final JankReason TIME_COST_MESSAGE;
    public static final JankReason UNKNOWN;
    public static final JankReason VIDEO_RECOMMEND_WORDS;
    public final String key;

    public static EnumEntries<JankReason> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static JankReason[] values() {
        return (JankReason[]) $VALUES.clone();
    }

    static {
        JankReason jankReason = new JankReason("CARD_CREATE", 0, "card_create_cost");
        CARD_CREATE = jankReason;
        JankReason jankReason2 = new JankReason("CARD_BIND", 1, "card_bind_cost");
        CARD_BIND = jankReason2;
        JankReason jankReason3 = new JankReason("CARD_ATTACH", 2, "card_attach_cost");
        CARD_ATTACH = jankReason3;
        JankReason jankReason4 = new JankReason("CARD_MEASURE_LAYOUT", 3, "card_measure_layout_cost");
        CARD_MEASURE_LAYOUT = jankReason4;
        JankReason jankReason5 = new JankReason("CARD_RECYCLE", 4, "card_recycle_cost");
        CARD_RECYCLE = jankReason5;
        JankReason jankReason6 = new JankReason("CARD_CACHE_WAIT", 5, "card_cache_wait_cost");
        CARD_CACHE_WAIT = jankReason6;
        JankReason jankReason7 = new JankReason("RV_SCROLL", 6, "rv_scroll_cost");
        RV_SCROLL = jankReason7;
        JankReason jankReason8 = new JankReason("TIME_COST_MESSAGE", 7, "dispatch_main_msg_cost");
        TIME_COST_MESSAGE = jankReason8;
        JankReason jankReason9 = new JankReason("LOAD_MORE", 8, "loadmore_cost");
        LOAD_MORE = jankReason9;
        JankReason jankReason10 = new JankReason("PLAY_VIDEO", 9, "play_cost");
        PLAY_VIDEO = jankReason10;
        JankReason jankReason11 = new JankReason("PAUSE_VIDEO", 10, "pause_video_cost");
        PAUSE_VIDEO = jankReason11;
        JankReason jankReason12 = new JankReason("LYNX_LIVE_CARD_BIND", 11, "lynx_live_card_bind_cost");
        LYNX_LIVE_CARD_BIND = jankReason12;
        JankReason jankReason13 = new JankReason("CALLBACK_ON_VIDEO_FIRST_FRAME", 12, "callback_on_video_first_frame_cost");
        CALLBACK_ON_VIDEO_FIRST_FRAME = jankReason13;
        JankReason jankReason14 = new JankReason("CALLBACK_ON_PHOTO_SLIDE_PROGRESS_CHANGED", 13, "callback_on_photo_slide_progress_changed");
        CALLBACK_ON_PHOTO_SLIDE_PROGRESS_CHANGED = jankReason14;
        JankReason jankReason15 = new JankReason("VIDEO_RECOMMEND_WORDS", 14, "video_recommend_words_cost");
        VIDEO_RECOMMEND_WORDS = jankReason15;
        JankReason jankReason16 = new JankReason("LYNX_CARD_UPDATE", 15, "lynx_card_update");
        LYNX_CARD_UPDATE = jankReason16;
        JankReason jankReason17 = new JankReason("PAGE_MEASURE_LAYOUT", 16, "page_measure_layout_cost");
        PAGE_MEASURE_LAYOUT = jankReason17;
        JankReason jankReason18 = new JankReason("BLOCK_FROM_LAST_FRAME", 17, "block_from_last_frame");
        BLOCK_FROM_LAST_FRAME = jankReason18;
        JankReason jankReason19 = new JankReason("CARD_PREFETCH", 18, "card_prefetch");
        CARD_PREFETCH = jankReason19;
        JankReason jankReason20 = new JankReason("MULTI_FACTOR", 19, "multi_factor");
        MULTI_FACTOR = jankReason20;
        JankReason jankReason21 = new JankReason("UNKNOWN", 20, "unknown");
        UNKNOWN = jankReason21;
        JankReason[] jankReasonArr = {jankReason, jankReason2, jankReason3, jankReason4, jankReason5, jankReason6, jankReason7, jankReason8, jankReason9, jankReason10, jankReason11, jankReason12, jankReason13, jankReason14, jankReason15, jankReason16, jankReason17, jankReason18, jankReason19, jankReason20, jankReason21};
        $VALUES = jankReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jankReasonArr);
    }

    public static JankReason valueOf(String str) {
        return (JankReason) Enum.valueOf(JankReason.class, str);
    }

    public JankReason(String str, int i, String str2) {
        this.key = str2;
    }
}
