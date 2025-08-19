package com.bytedance.android.livesdkapi.feed.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class FeedType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedType[] $VALUES;
    public static final FeedType COMMON_FEED;
    public static final FeedType FOLLOW_FEED;
    public static final FeedType HOT_FEED;

    public static EnumEntries<FeedType> getEntries() {
        return $ENTRIES;
    }

    public static FeedType[] values() {
        return (FeedType[]) $VALUES.clone();
    }

    static {
        FeedType feedType = new FeedType("COMMON_FEED", 0);
        COMMON_FEED = feedType;
        FeedType feedType2 = new FeedType("FOLLOW_FEED", 1);
        FOLLOW_FEED = feedType2;
        FeedType feedType3 = new FeedType("HOT_FEED", 2);
        HOT_FEED = feedType3;
        FeedType[] feedTypeArr = {feedType, feedType2, feedType3};
        $VALUES = feedTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedTypeArr);
    }

    public static FeedType valueOf(String str) {
        return (FeedType) Enum.valueOf(FeedType.class, str);
    }

    public FeedType(String str, int i) {
    }
}
