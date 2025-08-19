package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.performance.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class AtlasLiveScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtlasLiveScene[] $VALUES;
    public static final AtlasLiveScene DEFAULT;
    public static final AtlasLiveScene ENTER;
    public static final AtlasLiveScene ENTER_FEED;
    public static final AtlasLiveScene EXIT;
    public static final AtlasLiveScene WATCH;

    public static EnumEntries<AtlasLiveScene> getEntries() {
        return $ENTRIES;
    }

    public static AtlasLiveScene[] values() {
        return (AtlasLiveScene[]) $VALUES.clone();
    }

    static {
        AtlasLiveScene atlasLiveScene = new AtlasLiveScene("ENTER_FEED", 0);
        ENTER_FEED = atlasLiveScene;
        AtlasLiveScene atlasLiveScene2 = new AtlasLiveScene("ENTER", 1);
        ENTER = atlasLiveScene2;
        AtlasLiveScene atlasLiveScene3 = new AtlasLiveScene("WATCH", 2);
        WATCH = atlasLiveScene3;
        AtlasLiveScene atlasLiveScene4 = new AtlasLiveScene("EXIT", 3);
        EXIT = atlasLiveScene4;
        AtlasLiveScene atlasLiveScene5 = new AtlasLiveScene("DEFAULT", 4);
        DEFAULT = atlasLiveScene5;
        AtlasLiveScene[] atlasLiveSceneArr = {atlasLiveScene, atlasLiveScene2, atlasLiveScene3, atlasLiveScene4, atlasLiveScene5};
        $VALUES = atlasLiveSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atlasLiveSceneArr);
    }

    public static AtlasLiveScene valueOf(String str) {
        return (AtlasLiveScene) Enum.valueOf(AtlasLiveScene.class, str);
    }

    public AtlasLiveScene(String str, int i) {
    }
}
