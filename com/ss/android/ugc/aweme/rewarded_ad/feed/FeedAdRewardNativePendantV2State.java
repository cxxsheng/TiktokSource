package com.ss.android.ugc.aweme.rewarded_ad.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedAdRewardNativePendantV2State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedAdRewardNativePendantV2State[] $VALUES;
    public static final FeedAdRewardNativePendantV2State FINISH;
    public static final FeedAdRewardNativePendantV2State IN_PROGRESS;
    public static final FeedAdRewardNativePendantV2State START;

    public static EnumEntries<FeedAdRewardNativePendantV2State> getEntries() {
        return $ENTRIES;
    }

    public static FeedAdRewardNativePendantV2State[] values() {
        return (FeedAdRewardNativePendantV2State[]) $VALUES.clone();
    }

    static {
        FeedAdRewardNativePendantV2State feedAdRewardNativePendantV2State = new FeedAdRewardNativePendantV2State("START", 0);
        START = feedAdRewardNativePendantV2State;
        FeedAdRewardNativePendantV2State feedAdRewardNativePendantV2State2 = new FeedAdRewardNativePendantV2State("IN_PROGRESS", 1);
        IN_PROGRESS = feedAdRewardNativePendantV2State2;
        FeedAdRewardNativePendantV2State feedAdRewardNativePendantV2State3 = new FeedAdRewardNativePendantV2State("FINISH", 2);
        FINISH = feedAdRewardNativePendantV2State3;
        FeedAdRewardNativePendantV2State[] feedAdRewardNativePendantV2StateArr = {feedAdRewardNativePendantV2State, feedAdRewardNativePendantV2State2, feedAdRewardNativePendantV2State3};
        $VALUES = feedAdRewardNativePendantV2StateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedAdRewardNativePendantV2StateArr);
    }

    public static FeedAdRewardNativePendantV2State valueOf(String str) {
        return (FeedAdRewardNativePendantV2State) Enum.valueOf(FeedAdRewardNativePendantV2State.class, str);
    }

    public FeedAdRewardNativePendantV2State(String str, int i) {
    }
}
