package com.ss.android.ugc.aweme.commercialize.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedAdComponentPreloadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedAdComponentPreloadState[] $VALUES;
    public static final FeedAdComponentPreloadState DONE;
    public static final FeedAdComponentPreloadState IDLE;
    public static final FeedAdComponentPreloadState RUNNING;

    public static EnumEntries<FeedAdComponentPreloadState> getEntries() {
        return $ENTRIES;
    }

    public static FeedAdComponentPreloadState[] values() {
        return (FeedAdComponentPreloadState[]) $VALUES.clone();
    }

    static {
        FeedAdComponentPreloadState feedAdComponentPreloadState = new FeedAdComponentPreloadState("IDLE", 0);
        IDLE = feedAdComponentPreloadState;
        FeedAdComponentPreloadState feedAdComponentPreloadState2 = new FeedAdComponentPreloadState("RUNNING", 1);
        RUNNING = feedAdComponentPreloadState2;
        FeedAdComponentPreloadState feedAdComponentPreloadState3 = new FeedAdComponentPreloadState("DONE", 2);
        DONE = feedAdComponentPreloadState3;
        FeedAdComponentPreloadState[] feedAdComponentPreloadStateArr = {feedAdComponentPreloadState, feedAdComponentPreloadState2, feedAdComponentPreloadState3};
        $VALUES = feedAdComponentPreloadStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedAdComponentPreloadStateArr);
    }

    public static FeedAdComponentPreloadState valueOf(String str) {
        return (FeedAdComponentPreloadState) Enum.valueOf(FeedAdComponentPreloadState.class, str);
    }

    public FeedAdComponentPreloadState(String str, int i) {
    }
}
