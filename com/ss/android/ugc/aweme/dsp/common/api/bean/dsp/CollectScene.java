package com.ss.android.ugc.aweme.dsp.common.api.bean.dsp;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class CollectScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectScene[] $VALUES;
    public static final CollectScene COLLECTION;
    public static final CollectScene FEED;
    public static final CollectScene FULL_SONG;
    public static final CollectScene MULTIPLE;
    public static final CollectScene POST;
    public static final CollectScene RECOMMEND_COLLECTION;
    public static final CollectScene TOP_CHAT;
    public int value;

    public static EnumEntries<CollectScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CollectScene[] values() {
        return (CollectScene[]) $VALUES.clone();
    }

    static {
        CollectScene collectScene = new CollectScene("FEED", 0, 10);
        FEED = collectScene;
        CollectScene collectScene2 = new CollectScene("TOP_CHAT", 1, 11);
        TOP_CHAT = collectScene2;
        CollectScene collectScene3 = new CollectScene("COLLECTION", 2, 12);
        COLLECTION = collectScene3;
        CollectScene collectScene4 = new CollectScene("RECOMMEND_COLLECTION", 3, 13);
        RECOMMEND_COLLECTION = collectScene4;
        CollectScene collectScene5 = new CollectScene("POST", 4, 16);
        POST = collectScene5;
        CollectScene collectScene6 = new CollectScene("FULL_SONG", 5, 17);
        FULL_SONG = collectScene6;
        CollectScene collectScene7 = new CollectScene("MULTIPLE", 6, 19);
        MULTIPLE = collectScene7;
        CollectScene[] collectSceneArr = {collectScene, collectScene2, collectScene3, collectScene4, collectScene5, collectScene6, collectScene7};
        $VALUES = collectSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectSceneArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static CollectScene valueOf(String str) {
        return (CollectScene) Enum.valueOf(CollectScene.class, str);
    }

    public CollectScene(String str, int i, int i2) {
        this.value = i2;
    }
}
