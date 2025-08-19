package com.bytedance.android.livesdk.utils.landscape;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class FeedAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedAction[] $VALUES;
    public static final FeedAction CONSUME;
    public static final FeedAction NONE;
    public static final FeedAction PRODUCE;
    public final int value;

    public static EnumEntries<FeedAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FeedAction[] values() {
        return (FeedAction[]) $VALUES.clone();
    }

    static {
        FeedAction feedAction = new FeedAction("NONE", 0, 0);
        NONE = feedAction;
        FeedAction feedAction2 = new FeedAction("PRODUCE", 1, 1);
        PRODUCE = feedAction2;
        FeedAction feedAction3 = new FeedAction("CONSUME", 2, 2);
        CONSUME = feedAction3;
        FeedAction[] feedActionArr = {feedAction, feedAction2, feedAction3};
        $VALUES = feedActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedActionArr);
    }

    public static FeedAction valueOf(String str) {
        return (FeedAction) Enum.valueOf(FeedAction.class, str);
    }

    public FeedAction(String str, int i, int i2) {
        this.value = i2;
    }
}
