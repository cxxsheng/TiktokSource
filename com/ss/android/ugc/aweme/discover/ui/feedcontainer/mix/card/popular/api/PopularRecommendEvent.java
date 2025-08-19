package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api;

import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class PopularRecommendEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopularRecommendEvent[] $VALUES;
    public static final PopularRecommendEvent CLICK;

    @Deprecated(message = "只有一期卡使用, 待下线", replaceWith = @ReplaceWith(expression = "NATIVE_REQUEST, CLICK", imports = {}))
    public static final PopularRecommendEvent EXPAND_VIDEO;
    public static final PopularRecommendEvent LYNX_REQUEST;
    public static final PopularRecommendEvent NATIVE_REQUEST;
    public static final PopularRecommendEvent PAUSE_PLAY;
    public static final PopularRecommendEvent PLAY_COMPLETED;
    public static final PopularRecommendEvent RENDER_FIRST_FRAME;
    public static final PopularRecommendEvent RESUME_PLAY;

    @Deprecated(message = "只有评论单卡使用, 待下线", replaceWith = @ReplaceWith(expression = "CLICK", imports = {}))
    public static final PopularRecommendEvent SINGLE_COMMENT_CARD_CLICK;

    public static EnumEntries<PopularRecommendEvent> getEntries() {
        return $ENTRIES;
    }

    public static PopularRecommendEvent[] values() {
        return (PopularRecommendEvent[]) $VALUES.clone();
    }

    static {
        PopularRecommendEvent popularRecommendEvent = new PopularRecommendEvent("EXPAND_VIDEO", 0);
        EXPAND_VIDEO = popularRecommendEvent;
        PopularRecommendEvent popularRecommendEvent2 = new PopularRecommendEvent("RENDER_FIRST_FRAME", 1);
        RENDER_FIRST_FRAME = popularRecommendEvent2;
        PopularRecommendEvent popularRecommendEvent3 = new PopularRecommendEvent("RESUME_PLAY", 2);
        RESUME_PLAY = popularRecommendEvent3;
        PopularRecommendEvent popularRecommendEvent4 = new PopularRecommendEvent("PAUSE_PLAY", 3);
        PAUSE_PLAY = popularRecommendEvent4;
        PopularRecommendEvent popularRecommendEvent5 = new PopularRecommendEvent("PLAY_COMPLETED", 4);
        PLAY_COMPLETED = popularRecommendEvent5;
        PopularRecommendEvent popularRecommendEvent6 = new PopularRecommendEvent("LYNX_REQUEST", 5);
        LYNX_REQUEST = popularRecommendEvent6;
        PopularRecommendEvent popularRecommendEvent7 = new PopularRecommendEvent("NATIVE_REQUEST", 6);
        NATIVE_REQUEST = popularRecommendEvent7;
        PopularRecommendEvent popularRecommendEvent8 = new PopularRecommendEvent("SINGLE_COMMENT_CARD_CLICK", 7);
        SINGLE_COMMENT_CARD_CLICK = popularRecommendEvent8;
        PopularRecommendEvent popularRecommendEvent9 = new PopularRecommendEvent("CLICK", 8);
        CLICK = popularRecommendEvent9;
        PopularRecommendEvent[] popularRecommendEventArr = {popularRecommendEvent, popularRecommendEvent2, popularRecommendEvent3, popularRecommendEvent4, popularRecommendEvent5, popularRecommendEvent6, popularRecommendEvent7, popularRecommendEvent8, popularRecommendEvent9};
        $VALUES = popularRecommendEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popularRecommendEventArr);
    }

    public static PopularRecommendEvent valueOf(String str) {
        return (PopularRecommendEvent) Enum.valueOf(PopularRecommendEvent.class, str);
    }

    public PopularRecommendEvent(String str, int i) {
    }
}
