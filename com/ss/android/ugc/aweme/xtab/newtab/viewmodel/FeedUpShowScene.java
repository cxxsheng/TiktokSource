package com.ss.android.ugc.aweme.xtab.newtab.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedUpShowScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedUpShowScene[] $VALUES;
    public static final FeedUpShowScene CAPSULE;
    public static final FeedUpShowScene FULL_FEED_TOP_BAR;
    public static final FeedUpShowScene NONE;
    public final String desc;

    public static EnumEntries<FeedUpShowScene> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static FeedUpShowScene[] values() {
        return (FeedUpShowScene[]) $VALUES.clone();
    }

    static {
        FeedUpShowScene feedUpShowScene = new FeedUpShowScene("NONE", 0, "不展示");
        NONE = feedUpShowScene;
        FeedUpShowScene feedUpShowScene2 = new FeedUpShowScene("CAPSULE", 1, "胶囊");
        CAPSULE = feedUpShowScene2;
        FeedUpShowScene feedUpShowScene3 = new FeedUpShowScene("FULL_FEED_TOP_BAR", 2, "置顶操作栏");
        FULL_FEED_TOP_BAR = feedUpShowScene3;
        FeedUpShowScene[] feedUpShowSceneArr = {feedUpShowScene, feedUpShowScene2, feedUpShowScene3};
        $VALUES = feedUpShowSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedUpShowSceneArr);
    }

    public static FeedUpShowScene valueOf(String str) {
        return (FeedUpShowScene) Enum.valueOf(FeedUpShowScene.class, str);
    }

    public FeedUpShowScene(String str, int i, String str2) {
        this.desc = str2;
    }
}
