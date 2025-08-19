package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.performance.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class AtlasCoreScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtlasCoreScene[] $VALUES;
    public static final AtlasCoreScene ENTER_ROOM;
    public final int bit = 1;

    public static EnumEntries<AtlasCoreScene> getEntries() {
        return $ENTRIES;
    }

    public final int getBit() {
        return this.bit;
    }

    public static AtlasCoreScene[] values() {
        return (AtlasCoreScene[]) $VALUES.clone();
    }

    static {
        AtlasCoreScene atlasCoreScene = new AtlasCoreScene();
        ENTER_ROOM = atlasCoreScene;
        AtlasCoreScene[] atlasCoreSceneArr = {atlasCoreScene};
        $VALUES = atlasCoreSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atlasCoreSceneArr);
    }

    public static AtlasCoreScene valueOf(String str) {
        return (AtlasCoreScene) Enum.valueOf(AtlasCoreScene.class, str);
    }
}
