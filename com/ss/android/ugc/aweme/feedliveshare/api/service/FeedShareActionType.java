package com.ss.android.ugc.aweme.feedliveshare.api.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class FeedShareActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedShareActionType[] $VALUES;
    public final int value;
    public static final FeedShareActionType UNSUPPORT = new FeedShareActionType("UNSUPPORT", 0, 0);
    public static final FeedShareActionType AFTER_DISLIKE = new FeedShareActionType("AFTER_DISLIKE", 1, 1);
    public static final FeedShareActionType AFTER_FOLLOW = new FeedShareActionType("AFTER_FOLLOW", 2, 2);
    public static final FeedShareActionType AFTER_REPORT = new FeedShareActionType("AFTER_REPORT", 3, 3);

    public static final /* synthetic */ FeedShareActionType[] $values() {
        return new FeedShareActionType[]{UNSUPPORT, AFTER_DISLIKE, AFTER_FOLLOW, AFTER_REPORT};
    }

    public static EnumEntries<FeedShareActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FeedShareActionType[] values() {
        return (FeedShareActionType[]) $VALUES.clone();
    }

    static {
        FeedShareActionType[] feedShareActionTypeArr$values = $values();
        $VALUES = feedShareActionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(feedShareActionTypeArr$values);
    }

    public static FeedShareActionType valueOf(String str) {
        return (FeedShareActionType) Enum.valueOf(FeedShareActionType.class, str);
    }

    public FeedShareActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
