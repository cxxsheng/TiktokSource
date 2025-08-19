package com.ss.android.ugc.aweme.search.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes49.dex */
public final class TraceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TraceType[] $VALUES;
    public static final TraceType CALLBACK_ON_PHOTO_SLIDE_PROGRESS_CHANGED;
    public static final TraceType CALLBACK_ON_VIDEO_FIRST_FRAME;
    public static final TraceType CARDS_RECYCLED;
    public static final TraceType CARD_ATTACH;
    public static final TraceType CARD_BIND;
    public static final TraceType CARD_CACHE_POP;
    public static final TraceType CARD_CREATE;
    public static final TraceType CARD_MEASURE_LAYOUT;
    public static final TraceType CARD_PREFETCH;
    public static final TraceType LOAD_MORE;
    public static final TraceType LOOPER_MESSAGE;
    public static final TraceType LYNX_CARD_UPDATE;
    public static final TraceType LYNX_LIVE_CARD_BIND;
    public static final TraceType NORMAL;
    public static final TraceType PAGE_MEASURE_LAYOUT;
    public static final TraceType PAUSE_VIDEO;
    public static final TraceType PLAY_VIDEO;
    public static final TraceType RV_SCROLL;
    public static final TraceType VIDEO_RECOMMEND_WORDS;

    public static EnumEntries<TraceType> getEntries() {
        return $ENTRIES;
    }

    public static TraceType[] values() {
        return (TraceType[]) $VALUES.clone();
    }

    static {
        TraceType traceType = new TraceType("CARD_CREATE", 0);
        CARD_CREATE = traceType;
        TraceType traceType2 = new TraceType("CARD_BIND", 1);
        CARD_BIND = traceType2;
        TraceType traceType3 = new TraceType("CARD_ATTACH", 2);
        CARD_ATTACH = traceType3;
        TraceType traceType4 = new TraceType("CARDS_RECYCLED", 3);
        CARDS_RECYCLED = traceType4;
        TraceType traceType5 = new TraceType("CARD_MEASURE_LAYOUT", 4);
        CARD_MEASURE_LAYOUT = traceType5;
        TraceType traceType6 = new TraceType("RV_SCROLL", 5);
        RV_SCROLL = traceType6;
        TraceType traceType7 = new TraceType("CARD_PREFETCH", 6);
        CARD_PREFETCH = traceType7;
        TraceType traceType8 = new TraceType("CARD_CACHE_POP", 7);
        CARD_CACHE_POP = traceType8;
        TraceType traceType9 = new TraceType("LOOPER_MESSAGE", 8);
        LOOPER_MESSAGE = traceType9;
        TraceType traceType10 = new TraceType("LOAD_MORE", 9);
        LOAD_MORE = traceType10;
        TraceType traceType11 = new TraceType("PLAY_VIDEO", 10);
        PLAY_VIDEO = traceType11;
        TraceType traceType12 = new TraceType("PAUSE_VIDEO", 11);
        PAUSE_VIDEO = traceType12;
        TraceType traceType13 = new TraceType("CALLBACK_ON_VIDEO_FIRST_FRAME", 12);
        CALLBACK_ON_VIDEO_FIRST_FRAME = traceType13;
        TraceType traceType14 = new TraceType("CALLBACK_ON_PHOTO_SLIDE_PROGRESS_CHANGED", 13);
        CALLBACK_ON_PHOTO_SLIDE_PROGRESS_CHANGED = traceType14;
        TraceType traceType15 = new TraceType("LYNX_LIVE_CARD_BIND", 14);
        LYNX_LIVE_CARD_BIND = traceType15;
        TraceType traceType16 = new TraceType("VIDEO_RECOMMEND_WORDS", 15);
        VIDEO_RECOMMEND_WORDS = traceType16;
        TraceType traceType17 = new TraceType("LYNX_CARD_UPDATE", 16);
        LYNX_CARD_UPDATE = traceType17;
        TraceType traceType18 = new TraceType("PAGE_MEASURE_LAYOUT", 17);
        PAGE_MEASURE_LAYOUT = traceType18;
        TraceType traceType19 = new TraceType("NORMAL", 18);
        NORMAL = traceType19;
        TraceType[] traceTypeArr = {traceType, traceType2, traceType3, traceType4, traceType5, traceType6, traceType7, traceType8, traceType9, traceType10, traceType11, traceType12, traceType13, traceType14, traceType15, traceType16, traceType17, traceType18, traceType19};
        $VALUES = traceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(traceTypeArr);
    }

    public static TraceType valueOf(String str) {
        return (TraceType) Enum.valueOf(TraceType.class, str);
    }

    public TraceType(String str, int i) {
    }
}
