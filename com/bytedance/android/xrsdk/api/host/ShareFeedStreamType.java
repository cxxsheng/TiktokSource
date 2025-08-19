package com.bytedance.android.xrsdk.api.host;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ShareFeedStreamType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareFeedStreamType[] $VALUES;
    public static final ShareFeedStreamType CHALLENGE_LIST;
    public static final ShareFeedStreamType FAVORITE;
    public static final ShareFeedStreamType LIVE;
    public static final ShareFeedStreamType MEDIA_LIST;
    public static final ShareFeedStreamType PUBLISH;
    public static final ShareFeedStreamType RECOMMEND;
    public static final ShareFeedStreamType SEARCH_LIST;
    public static final ShareFeedStreamType UNKNOWN;
    public final int value;

    public static EnumEntries<ShareFeedStreamType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ShareFeedStreamType[] values() {
        return (ShareFeedStreamType[]) $VALUES.clone();
    }

    static {
        ShareFeedStreamType shareFeedStreamType = new ShareFeedStreamType("UNKNOWN", 0, 0);
        UNKNOWN = shareFeedStreamType;
        ShareFeedStreamType shareFeedStreamType2 = new ShareFeedStreamType("RECOMMEND", 1, 1);
        RECOMMEND = shareFeedStreamType2;
        ShareFeedStreamType shareFeedStreamType3 = new ShareFeedStreamType("PUBLISH", 2, 2);
        PUBLISH = shareFeedStreamType3;
        ShareFeedStreamType shareFeedStreamType4 = new ShareFeedStreamType("FAVORITE", 3, 3);
        FAVORITE = shareFeedStreamType4;
        ShareFeedStreamType shareFeedStreamType5 = new ShareFeedStreamType("CHALLENGE_LIST", 4, 4);
        CHALLENGE_LIST = shareFeedStreamType5;
        ShareFeedStreamType shareFeedStreamType6 = new ShareFeedStreamType("MEDIA_LIST", 5, 5);
        MEDIA_LIST = shareFeedStreamType6;
        ShareFeedStreamType shareFeedStreamType7 = new ShareFeedStreamType("SEARCH_LIST", 6, 6);
        SEARCH_LIST = shareFeedStreamType7;
        ShareFeedStreamType shareFeedStreamType8 = new ShareFeedStreamType("LIVE", 7, 7);
        LIVE = shareFeedStreamType8;
        ShareFeedStreamType[] shareFeedStreamTypeArr = {shareFeedStreamType, shareFeedStreamType2, shareFeedStreamType3, shareFeedStreamType4, shareFeedStreamType5, shareFeedStreamType6, shareFeedStreamType7, shareFeedStreamType8};
        $VALUES = shareFeedStreamTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareFeedStreamTypeArr);
    }

    public static ShareFeedStreamType valueOf(String str) {
        return (ShareFeedStreamType) Enum.valueOf(ShareFeedStreamType.class, str);
    }

    public ShareFeedStreamType(String str, int i, int i2) {
        this.value = i2;
    }
}
