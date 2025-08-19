package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.performance.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AtlasSlideScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtlasSlideScene[] $VALUES;
    public static final AtlasSlideScene DRAG;
    public static final AtlasSlideScene IDLE;
    public static final AtlasSlideScene SETTLING;

    public static EnumEntries<AtlasSlideScene> getEntries() {
        return $ENTRIES;
    }

    public static AtlasSlideScene[] values() {
        return (AtlasSlideScene[]) $VALUES.clone();
    }

    static {
        AtlasSlideScene atlasSlideScene = new AtlasSlideScene("IDLE", 0);
        IDLE = atlasSlideScene;
        AtlasSlideScene atlasSlideScene2 = new AtlasSlideScene("DRAG", 1);
        DRAG = atlasSlideScene2;
        AtlasSlideScene atlasSlideScene3 = new AtlasSlideScene("SETTLING", 2);
        SETTLING = atlasSlideScene3;
        AtlasSlideScene[] atlasSlideSceneArr = {atlasSlideScene, atlasSlideScene2, atlasSlideScene3};
        $VALUES = atlasSlideSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atlasSlideSceneArr);
    }

    public static AtlasSlideScene valueOf(String str) {
        return (AtlasSlideScene) Enum.valueOf(AtlasSlideScene.class, str);
    }

    public AtlasSlideScene(String str, int i) {
    }
}
