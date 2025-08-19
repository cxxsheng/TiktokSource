package com.ss.android.ugc.aweme.feedliveshare.api;

import com.byted.mgl.merge.local.BuildConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class FeedLiveShareConstants$FeedShareRequestActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedLiveShareConstants$FeedShareRequestActionType[] $VALUES;
    public static final FeedLiveShareConstants$FeedShareRequestActionType INSERT;
    public static final FeedLiveShareConstants$FeedShareRequestActionType REPLACE;
    public static final FeedLiveShareConstants$FeedShareRequestActionType SYNC;
    public final int value;

    public static EnumEntries<FeedLiveShareConstants$FeedShareRequestActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FeedLiveShareConstants$FeedShareRequestActionType[] values() {
        return (FeedLiveShareConstants$FeedShareRequestActionType[]) $VALUES.clone();
    }

    static {
        FeedLiveShareConstants$FeedShareRequestActionType feedLiveShareConstants$FeedShareRequestActionType = new FeedLiveShareConstants$FeedShareRequestActionType("INSERT", 0, 10001);
        INSERT = feedLiveShareConstants$FeedShareRequestActionType;
        FeedLiveShareConstants$FeedShareRequestActionType feedLiveShareConstants$FeedShareRequestActionType2 = new FeedLiveShareConstants$FeedShareRequestActionType("SYNC", 1, BuildConfig.VERSION_CODE);
        SYNC = feedLiveShareConstants$FeedShareRequestActionType2;
        FeedLiveShareConstants$FeedShareRequestActionType feedLiveShareConstants$FeedShareRequestActionType3 = new FeedLiveShareConstants$FeedShareRequestActionType("REPLACE", 2, 10003);
        REPLACE = feedLiveShareConstants$FeedShareRequestActionType3;
        FeedLiveShareConstants$FeedShareRequestActionType[] feedLiveShareConstants$FeedShareRequestActionTypeArr = {feedLiveShareConstants$FeedShareRequestActionType, feedLiveShareConstants$FeedShareRequestActionType2, feedLiveShareConstants$FeedShareRequestActionType3};
        $VALUES = feedLiveShareConstants$FeedShareRequestActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedLiveShareConstants$FeedShareRequestActionTypeArr);
    }

    public static FeedLiveShareConstants$FeedShareRequestActionType valueOf(String str) {
        return (FeedLiveShareConstants$FeedShareRequestActionType) Enum.valueOf(FeedLiveShareConstants$FeedShareRequestActionType.class, str);
    }

    public FeedLiveShareConstants$FeedShareRequestActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
