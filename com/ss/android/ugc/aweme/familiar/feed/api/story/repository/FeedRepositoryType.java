package com.ss.android.ugc.aweme.familiar.feed.api.story.repository;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class FeedRepositoryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedRepositoryType[] $VALUES;
    public static final FeedRepositoryType CLOSE_MOMENT_REPO;
    public static final FeedRepositoryType DEFAULT;
    public static final FeedRepositoryType INFINITE_MIX_REPO;
    public static final FeedRepositoryType MIX_REPO;
    public static final FeedRepositoryType PLAYLET_REPO;
    public static final FeedRepositoryType STORY_PAGE_REPO;
    public static final FeedRepositoryType STORY_PROFILE_REPO;
    public static final FeedRepositoryType STORY_REPO;

    public static EnumEntries<FeedRepositoryType> getEntries() {
        return $ENTRIES;
    }

    public static FeedRepositoryType[] values() {
        return (FeedRepositoryType[]) $VALUES.clone();
    }

    static {
        FeedRepositoryType feedRepositoryType = new FeedRepositoryType("DEFAULT", 0);
        DEFAULT = feedRepositoryType;
        FeedRepositoryType feedRepositoryType2 = new FeedRepositoryType("STORY_REPO", 1);
        STORY_REPO = feedRepositoryType2;
        FeedRepositoryType feedRepositoryType3 = new FeedRepositoryType("STORY_PAGE_REPO", 2);
        STORY_PAGE_REPO = feedRepositoryType3;
        FeedRepositoryType feedRepositoryType4 = new FeedRepositoryType("STORY_PROFILE_REPO", 3);
        STORY_PROFILE_REPO = feedRepositoryType4;
        FeedRepositoryType feedRepositoryType5 = new FeedRepositoryType("CLOSE_MOMENT_REPO", 4);
        CLOSE_MOMENT_REPO = feedRepositoryType5;
        FeedRepositoryType feedRepositoryType6 = new FeedRepositoryType("MIX_REPO", 5);
        MIX_REPO = feedRepositoryType6;
        FeedRepositoryType feedRepositoryType7 = new FeedRepositoryType("INFINITE_MIX_REPO", 6);
        INFINITE_MIX_REPO = feedRepositoryType7;
        FeedRepositoryType feedRepositoryType8 = new FeedRepositoryType("PLAYLET_REPO", 7);
        PLAYLET_REPO = feedRepositoryType8;
        FeedRepositoryType[] feedRepositoryTypeArr = {feedRepositoryType, feedRepositoryType2, feedRepositoryType3, feedRepositoryType4, feedRepositoryType5, feedRepositoryType6, feedRepositoryType7, feedRepositoryType8};
        $VALUES = feedRepositoryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedRepositoryTypeArr);
    }

    public static FeedRepositoryType valueOf(String str) {
        return (FeedRepositoryType) Enum.valueOf(FeedRepositoryType.class, str);
    }

    public FeedRepositoryType(String str, int i) {
    }
}
