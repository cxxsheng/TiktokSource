package com.ss.android.ugc.aweme.feed.extend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class FeedDecoupleScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedDecoupleScene[] $VALUES;
    public static final FeedDecoupleScene FEED_COMMENT;
    public static final FeedDecoupleScene FEED_MUSIC_COVER;
    public static final FeedDecoupleScene FEED_SHARE;

    public static EnumEntries<FeedDecoupleScene> getEntries() {
        return $ENTRIES;
    }

    public static FeedDecoupleScene[] values() {
        return (FeedDecoupleScene[]) $VALUES.clone();
    }

    static {
        FeedDecoupleScene feedDecoupleScene = new FeedDecoupleScene("FEED_COMMENT", 0);
        FEED_COMMENT = feedDecoupleScene;
        FeedDecoupleScene feedDecoupleScene2 = new FeedDecoupleScene("FEED_SHARE", 1);
        FEED_SHARE = feedDecoupleScene2;
        FeedDecoupleScene feedDecoupleScene3 = new FeedDecoupleScene("FEED_MUSIC_COVER", 2);
        FEED_MUSIC_COVER = feedDecoupleScene3;
        FeedDecoupleScene[] feedDecoupleSceneArr = {feedDecoupleScene, feedDecoupleScene2, feedDecoupleScene3};
        $VALUES = feedDecoupleSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedDecoupleSceneArr);
    }

    public static FeedDecoupleScene valueOf(String str) {
        return (FeedDecoupleScene) Enum.valueOf(FeedDecoupleScene.class, str);
    }

    public FeedDecoupleScene(String str, int i) {
    }
}
