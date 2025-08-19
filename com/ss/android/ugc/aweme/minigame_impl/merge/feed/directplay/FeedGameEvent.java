package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class FeedGameEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedGameEvent[] $VALUES;
    public static final FeedGameEvent LOADED;
    public static final FeedGameEvent LOADED_FAILED;
    public static final FeedGameEvent LOADED_TIMEOUT;
    public static final FeedGameEvent LOADING;
    public static final FeedGameEvent SHOW;
    public final int event;

    public static EnumEntries<FeedGameEvent> getEntries() {
        return $ENTRIES;
    }

    public final int getEvent() {
        return this.event;
    }

    public static FeedGameEvent[] values() {
        return (FeedGameEvent[]) $VALUES.clone();
    }

    static {
        FeedGameEvent feedGameEvent = new FeedGameEvent("LOADING", 0, 1);
        LOADING = feedGameEvent;
        FeedGameEvent feedGameEvent2 = new FeedGameEvent("LOADED", 1, 2);
        LOADED = feedGameEvent2;
        FeedGameEvent feedGameEvent3 = new FeedGameEvent("LOADED_FAILED", 2, 3);
        LOADED_FAILED = feedGameEvent3;
        FeedGameEvent feedGameEvent4 = new FeedGameEvent("SHOW", 3, 4);
        SHOW = feedGameEvent4;
        FeedGameEvent feedGameEvent5 = new FeedGameEvent("LOADED_TIMEOUT", 4, 5);
        LOADED_TIMEOUT = feedGameEvent5;
        FeedGameEvent[] feedGameEventArr = {feedGameEvent, feedGameEvent2, feedGameEvent3, feedGameEvent4, feedGameEvent5};
        $VALUES = feedGameEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedGameEventArr);
    }

    public static FeedGameEvent valueOf(String str) {
        return (FeedGameEvent) Enum.valueOf(FeedGameEvent.class, str);
    }

    public FeedGameEvent(String str, int i, int i2) {
        this.event = i2;
    }
}
