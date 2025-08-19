package com.ss.android.ugc.aweme.rewarded_ad.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedAdRewardPendantShowStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedAdRewardPendantShowStyle[] $VALUES;
    public static final FeedAdRewardPendantShowStyle SHOW_DIRECTLY;
    public static final FeedAdRewardPendantShowStyle SHOW_GUIDE;

    public static EnumEntries<FeedAdRewardPendantShowStyle> getEntries() {
        return $ENTRIES;
    }

    public static FeedAdRewardPendantShowStyle[] values() {
        return (FeedAdRewardPendantShowStyle[]) $VALUES.clone();
    }

    static {
        FeedAdRewardPendantShowStyle feedAdRewardPendantShowStyle = new FeedAdRewardPendantShowStyle("SHOW_GUIDE", 0);
        SHOW_GUIDE = feedAdRewardPendantShowStyle;
        FeedAdRewardPendantShowStyle feedAdRewardPendantShowStyle2 = new FeedAdRewardPendantShowStyle("SHOW_DIRECTLY", 1);
        SHOW_DIRECTLY = feedAdRewardPendantShowStyle2;
        FeedAdRewardPendantShowStyle[] feedAdRewardPendantShowStyleArr = {feedAdRewardPendantShowStyle, feedAdRewardPendantShowStyle2};
        $VALUES = feedAdRewardPendantShowStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedAdRewardPendantShowStyleArr);
    }

    public static FeedAdRewardPendantShowStyle valueOf(String str) {
        return (FeedAdRewardPendantShowStyle) Enum.valueOf(FeedAdRewardPendantShowStyle.class, str);
    }

    public FeedAdRewardPendantShowStyle(String str, int i) {
    }
}
