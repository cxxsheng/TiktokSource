package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class FeedInnerLandscapeAnimEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedInnerLandscapeAnimEvent[] $VALUES;
    public static final FeedInnerLandscapeAnimEvent ENTER_ANIM_END_EVENT;
    public static final FeedInnerLandscapeAnimEvent ENTER_ANIM_EVENT;
    public static final FeedInnerLandscapeAnimEvent ENTER_ANIM_START_EVENT;
    public static final FeedInnerLandscapeAnimEvent EXIT_ANIM_END_EVENT;
    public static final FeedInnerLandscapeAnimEvent EXIT_ANIM_EVENT;

    public static EnumEntries<FeedInnerLandscapeAnimEvent> getEntries() {
        return $ENTRIES;
    }

    public static FeedInnerLandscapeAnimEvent[] values() {
        return (FeedInnerLandscapeAnimEvent[]) $VALUES.clone();
    }

    static {
        FeedInnerLandscapeAnimEvent feedInnerLandscapeAnimEvent = new FeedInnerLandscapeAnimEvent("ENTER_ANIM_EVENT", 0);
        ENTER_ANIM_EVENT = feedInnerLandscapeAnimEvent;
        FeedInnerLandscapeAnimEvent feedInnerLandscapeAnimEvent2 = new FeedInnerLandscapeAnimEvent("ENTER_ANIM_START_EVENT", 1);
        ENTER_ANIM_START_EVENT = feedInnerLandscapeAnimEvent2;
        FeedInnerLandscapeAnimEvent feedInnerLandscapeAnimEvent3 = new FeedInnerLandscapeAnimEvent("ENTER_ANIM_END_EVENT", 2);
        ENTER_ANIM_END_EVENT = feedInnerLandscapeAnimEvent3;
        FeedInnerLandscapeAnimEvent feedInnerLandscapeAnimEvent4 = new FeedInnerLandscapeAnimEvent("EXIT_ANIM_EVENT", 3);
        EXIT_ANIM_EVENT = feedInnerLandscapeAnimEvent4;
        FeedInnerLandscapeAnimEvent feedInnerLandscapeAnimEvent5 = new FeedInnerLandscapeAnimEvent("EXIT_ANIM_END_EVENT", 4);
        EXIT_ANIM_END_EVENT = feedInnerLandscapeAnimEvent5;
        FeedInnerLandscapeAnimEvent[] feedInnerLandscapeAnimEventArr = {feedInnerLandscapeAnimEvent, feedInnerLandscapeAnimEvent2, feedInnerLandscapeAnimEvent3, feedInnerLandscapeAnimEvent4, feedInnerLandscapeAnimEvent5};
        $VALUES = feedInnerLandscapeAnimEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedInnerLandscapeAnimEventArr);
    }

    public static FeedInnerLandscapeAnimEvent valueOf(String str) {
        return (FeedInnerLandscapeAnimEvent) Enum.valueOf(FeedInnerLandscapeAnimEvent.class, str);
    }

    public FeedInnerLandscapeAnimEvent(String str, int i) {
    }
}
