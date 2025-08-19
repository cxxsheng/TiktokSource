package com.ss.android.ugc.aweme.im.service.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class SceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SceneType[] $VALUES;
    public static final SceneType SCENE_TYPE_CHAT;
    public static final SceneType SCENE_TYPE_FEED_FAMILIAR;
    public static final SceneType SCENE_TYPE_FEED_RECOMMEND;
    public static final SceneType SCENE_TYPE_OTHER_FEED;
    public static final SceneType SCENE_TYPE_RAW_FRIEND;
    public static final SceneType SCENE_TYPE_SEARCH;
    public static final SceneType SCENE_TYPE_UNKNOWN;

    public static EnumEntries<SceneType> getEntries() {
        return $ENTRIES;
    }

    public static SceneType[] values() {
        return (SceneType[]) $VALUES.clone();
    }

    static {
        SceneType sceneType = new SceneType("SCENE_TYPE_UNKNOWN", 0);
        SCENE_TYPE_UNKNOWN = sceneType;
        SceneType sceneType2 = new SceneType("SCENE_TYPE_FEED_RECOMMEND", 1);
        SCENE_TYPE_FEED_RECOMMEND = sceneType2;
        SceneType sceneType3 = new SceneType("SCENE_TYPE_FEED_FAMILIAR", 2);
        SCENE_TYPE_FEED_FAMILIAR = sceneType3;
        SceneType sceneType4 = new SceneType("SCENE_TYPE_CHAT", 3);
        SCENE_TYPE_CHAT = sceneType4;
        SceneType sceneType5 = new SceneType("SCENE_TYPE_SEARCH", 4);
        SCENE_TYPE_SEARCH = sceneType5;
        SceneType sceneType6 = new SceneType("SCENE_TYPE_OTHER_FEED", 5);
        SCENE_TYPE_OTHER_FEED = sceneType6;
        SceneType sceneType7 = new SceneType("SCENE_TYPE_RAW_FRIEND", 6);
        SCENE_TYPE_RAW_FRIEND = sceneType7;
        SceneType[] sceneTypeArr = {sceneType, sceneType2, sceneType3, sceneType4, sceneType5, sceneType6, sceneType7};
        $VALUES = sceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneTypeArr);
    }

    public static SceneType valueOf(String str) {
        return (SceneType) Enum.valueOf(SceneType.class, str);
    }

    public SceneType(String str, int i) {
    }
}
