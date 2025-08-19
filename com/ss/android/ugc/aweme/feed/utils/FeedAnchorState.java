package com.ss.android.ugc.aweme.feed.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class FeedAnchorState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedAnchorState[] $VALUES;
    public static final FeedAnchorState HASINITVIEW;
    public static final FeedAnchorState ONBIND;
    public static final FeedAnchorState ONNEXTBEGIN;
    public static final FeedAnchorState ONNEXTEND;
    public final String state;

    public static EnumEntries<FeedAnchorState> getEntries() {
        return $ENTRIES;
    }

    public final String getState() {
        return this.state;
    }

    public static FeedAnchorState[] values() {
        return (FeedAnchorState[]) $VALUES.clone();
    }

    static {
        FeedAnchorState feedAnchorState = new FeedAnchorState("ONBIND", 0, "onbind");
        ONBIND = feedAnchorState;
        FeedAnchorState feedAnchorState2 = new FeedAnchorState("HASINITVIEW", 1, "hasInitView");
        HASINITVIEW = feedAnchorState2;
        FeedAnchorState feedAnchorState3 = new FeedAnchorState("ONNEXTBEGIN", 2, "onNextBegin");
        ONNEXTBEGIN = feedAnchorState3;
        FeedAnchorState feedAnchorState4 = new FeedAnchorState("ONNEXTEND", 3, "onNextEnd");
        ONNEXTEND = feedAnchorState4;
        FeedAnchorState[] feedAnchorStateArr = {feedAnchorState, feedAnchorState2, feedAnchorState3, feedAnchorState4};
        $VALUES = feedAnchorStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedAnchorStateArr);
    }

    public static FeedAnchorState valueOf(String str) {
        return (FeedAnchorState) Enum.valueOf(FeedAnchorState.class, str);
    }

    public FeedAnchorState(String str, int i, String str2) {
        this.state = str2;
    }
}
