package com.ss.android.ugc.aweme.rewarded_ad.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedAdRewardState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedAdRewardState[] $VALUES;
    public static final FeedAdRewardState EXPIRED;
    public static final FeedAdRewardState SENT;
    public static final FeedAdRewardState UNSENT;

    public static EnumEntries<FeedAdRewardState> getEntries() {
        return $ENTRIES;
    }

    public static FeedAdRewardState[] values() {
        return (FeedAdRewardState[]) $VALUES.clone();
    }

    static {
        FeedAdRewardState feedAdRewardState = new FeedAdRewardState("UNSENT", 0);
        UNSENT = feedAdRewardState;
        FeedAdRewardState feedAdRewardState2 = new FeedAdRewardState("SENT", 1);
        SENT = feedAdRewardState2;
        FeedAdRewardState feedAdRewardState3 = new FeedAdRewardState("EXPIRED", 2);
        EXPIRED = feedAdRewardState3;
        FeedAdRewardState[] feedAdRewardStateArr = {feedAdRewardState, feedAdRewardState2, feedAdRewardState3};
        $VALUES = feedAdRewardStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedAdRewardStateArr);
    }

    public static FeedAdRewardState valueOf(String str) {
        return (FeedAdRewardState) Enum.valueOf(FeedAdRewardState.class, str);
    }

    public FeedAdRewardState(String str, int i) {
    }
}
