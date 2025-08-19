package com.ss.android.ugc.aweme.trends.network;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class TrendsDetailMusicCollectBubbleDismissEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrendsDetailMusicCollectBubbleDismissEvent[] $VALUES;
    public static final TrendsDetailMusicCollectBubbleDismissEvent Default;
    public static final TrendsDetailMusicCollectBubbleDismissEvent Pause;
    public static final TrendsDetailMusicCollectBubbleDismissEvent Scroll;
    public static final TrendsDetailMusicCollectBubbleDismissEvent Uncollected;

    public static EnumEntries<TrendsDetailMusicCollectBubbleDismissEvent> getEntries() {
        return $ENTRIES;
    }

    public static TrendsDetailMusicCollectBubbleDismissEvent[] values() {
        return (TrendsDetailMusicCollectBubbleDismissEvent[]) $VALUES.clone();
    }

    static {
        TrendsDetailMusicCollectBubbleDismissEvent trendsDetailMusicCollectBubbleDismissEvent = new TrendsDetailMusicCollectBubbleDismissEvent("Default", 0);
        Default = trendsDetailMusicCollectBubbleDismissEvent;
        TrendsDetailMusicCollectBubbleDismissEvent trendsDetailMusicCollectBubbleDismissEvent2 = new TrendsDetailMusicCollectBubbleDismissEvent("Scroll", 1);
        Scroll = trendsDetailMusicCollectBubbleDismissEvent2;
        TrendsDetailMusicCollectBubbleDismissEvent trendsDetailMusicCollectBubbleDismissEvent3 = new TrendsDetailMusicCollectBubbleDismissEvent("Pause", 2);
        Pause = trendsDetailMusicCollectBubbleDismissEvent3;
        TrendsDetailMusicCollectBubbleDismissEvent trendsDetailMusicCollectBubbleDismissEvent4 = new TrendsDetailMusicCollectBubbleDismissEvent("Uncollected", 3);
        Uncollected = trendsDetailMusicCollectBubbleDismissEvent4;
        TrendsDetailMusicCollectBubbleDismissEvent[] trendsDetailMusicCollectBubbleDismissEventArr = {trendsDetailMusicCollectBubbleDismissEvent, trendsDetailMusicCollectBubbleDismissEvent2, trendsDetailMusicCollectBubbleDismissEvent3, trendsDetailMusicCollectBubbleDismissEvent4};
        $VALUES = trendsDetailMusicCollectBubbleDismissEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trendsDetailMusicCollectBubbleDismissEventArr);
    }

    public static TrendsDetailMusicCollectBubbleDismissEvent valueOf(String str) {
        return (TrendsDetailMusicCollectBubbleDismissEvent) Enum.valueOf(TrendsDetailMusicCollectBubbleDismissEvent.class, str);
    }

    public TrendsDetailMusicCollectBubbleDismissEvent(String str, int i) {
    }
}
