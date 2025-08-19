package com.ss.android.ugc.aweme.live.combine.roomenter.enterparam;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveFeedType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveFeedType[] $VALUES;
    public static final LiveFeedType TYPE_FOLLOW;
    public static final LiveFeedType TYPE_RECOMMEND;

    public static EnumEntries<LiveFeedType> getEntries() {
        return $ENTRIES;
    }

    public static LiveFeedType[] values() {
        return (LiveFeedType[]) $VALUES.clone();
    }

    static {
        LiveFeedType liveFeedType = new LiveFeedType("TYPE_FOLLOW", 0);
        TYPE_FOLLOW = liveFeedType;
        LiveFeedType liveFeedType2 = new LiveFeedType("TYPE_RECOMMEND", 1);
        TYPE_RECOMMEND = liveFeedType2;
        LiveFeedType[] liveFeedTypeArr = {liveFeedType, liveFeedType2};
        $VALUES = liveFeedTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveFeedTypeArr);
    }

    public static LiveFeedType valueOf(String str) {
        return (LiveFeedType) Enum.valueOf(LiveFeedType.class, str);
    }

    public LiveFeedType(String str, int i) {
    }
}
