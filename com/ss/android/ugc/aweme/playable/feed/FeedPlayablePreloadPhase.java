package com.ss.android.ugc.aweme.playable.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class FeedPlayablePreloadPhase {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedPlayablePreloadPhase[] $VALUES;
    public static final FeedPlayablePreloadPhase ACTIVATE_FAILED;
    public static final FeedPlayablePreloadPhase ACTIVATE_SUCCESS;
    public static final FeedPlayablePreloadPhase DOWNLOAD_FAILED;
    public static final FeedPlayablePreloadPhase DOWNLOAD_SUCCESS;
    public static final FeedPlayablePreloadPhase EMPTY;
    public static final FeedPlayablePreloadPhase START_DOWNLOAD;
    public final String status;

    public static EnumEntries<FeedPlayablePreloadPhase> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static FeedPlayablePreloadPhase[] values() {
        return (FeedPlayablePreloadPhase[]) $VALUES.clone();
    }

    static {
        FeedPlayablePreloadPhase feedPlayablePreloadPhase = new FeedPlayablePreloadPhase("EMPTY", 0, "");
        EMPTY = feedPlayablePreloadPhase;
        FeedPlayablePreloadPhase feedPlayablePreloadPhase2 = new FeedPlayablePreloadPhase("START_DOWNLOAD", 1, "download_start");
        START_DOWNLOAD = feedPlayablePreloadPhase2;
        FeedPlayablePreloadPhase feedPlayablePreloadPhase3 = new FeedPlayablePreloadPhase("DOWNLOAD_SUCCESS", 2, "download_success");
        DOWNLOAD_SUCCESS = feedPlayablePreloadPhase3;
        FeedPlayablePreloadPhase feedPlayablePreloadPhase4 = new FeedPlayablePreloadPhase("DOWNLOAD_FAILED", 3, "download_failed");
        DOWNLOAD_FAILED = feedPlayablePreloadPhase4;
        FeedPlayablePreloadPhase feedPlayablePreloadPhase5 = new FeedPlayablePreloadPhase("ACTIVATE_SUCCESS", 4, "activate_success");
        ACTIVATE_SUCCESS = feedPlayablePreloadPhase5;
        FeedPlayablePreloadPhase feedPlayablePreloadPhase6 = new FeedPlayablePreloadPhase("ACTIVATE_FAILED", 5, "activate_failed");
        ACTIVATE_FAILED = feedPlayablePreloadPhase6;
        FeedPlayablePreloadPhase[] feedPlayablePreloadPhaseArr = {feedPlayablePreloadPhase, feedPlayablePreloadPhase2, feedPlayablePreloadPhase3, feedPlayablePreloadPhase4, feedPlayablePreloadPhase5, feedPlayablePreloadPhase6};
        $VALUES = feedPlayablePreloadPhaseArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedPlayablePreloadPhaseArr);
    }

    public static FeedPlayablePreloadPhase valueOf(String str) {
        return (FeedPlayablePreloadPhase) Enum.valueOf(FeedPlayablePreloadPhase.class, str);
    }

    public FeedPlayablePreloadPhase(String str, int i, String str2) {
        this.status = str2;
    }
}
