package com.ss.android.ugc.aweme.feed.avatar_entrance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedAvatarEntranceIdentify {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedAvatarEntranceIdentify[] $VALUES;
    public static final FeedAvatarEntranceIdentify AI_SEARCH;
    public static final FeedAvatarEntranceIdentify FLOW;
    public static final FeedAvatarEntranceIdentify NOT_INIT;
    public final String bussinessType;
    public final int priority;

    public static EnumEntries<FeedAvatarEntranceIdentify> getEntries() {
        return $ENTRIES;
    }

    public final String getBussinessType() {
        return this.bussinessType;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static FeedAvatarEntranceIdentify[] values() {
        return (FeedAvatarEntranceIdentify[]) $VALUES.clone();
    }

    static {
        FeedAvatarEntranceIdentify feedAvatarEntranceIdentify = new FeedAvatarEntranceIdentify("NOT_INIT", 0, -1, "not_init");
        NOT_INIT = feedAvatarEntranceIdentify;
        FeedAvatarEntranceIdentify feedAvatarEntranceIdentify2 = new FeedAvatarEntranceIdentify("AI_SEARCH", 1, 1, "ai_search");
        AI_SEARCH = feedAvatarEntranceIdentify2;
        FeedAvatarEntranceIdentify feedAvatarEntranceIdentify3 = new FeedAvatarEntranceIdentify("FLOW", 2, 2, "doubao");
        FLOW = feedAvatarEntranceIdentify3;
        FeedAvatarEntranceIdentify[] feedAvatarEntranceIdentifyArr = {feedAvatarEntranceIdentify, feedAvatarEntranceIdentify2, feedAvatarEntranceIdentify3};
        $VALUES = feedAvatarEntranceIdentifyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedAvatarEntranceIdentifyArr);
    }

    public static FeedAvatarEntranceIdentify valueOf(String str) {
        return (FeedAvatarEntranceIdentify) Enum.valueOf(FeedAvatarEntranceIdentify.class, str);
    }

    public FeedAvatarEntranceIdentify(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.bussinessType = str2;
    }
}
