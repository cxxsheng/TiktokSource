package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.performance.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AtlasSceneState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtlasSceneState[] $VALUES;
    public static final AtlasSceneState BUSY;
    public static final AtlasSceneState IDLE;

    public static EnumEntries<AtlasSceneState> getEntries() {
        return $ENTRIES;
    }

    public static AtlasSceneState[] values() {
        return (AtlasSceneState[]) $VALUES.clone();
    }

    static {
        AtlasSceneState atlasSceneState = new AtlasSceneState("IDLE", 0);
        IDLE = atlasSceneState;
        AtlasSceneState atlasSceneState2 = new AtlasSceneState("BUSY", 1);
        BUSY = atlasSceneState2;
        AtlasSceneState[] atlasSceneStateArr = {atlasSceneState, atlasSceneState2};
        $VALUES = atlasSceneStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atlasSceneStateArr);
    }

    public static AtlasSceneState valueOf(String str) {
        return (AtlasSceneState) Enum.valueOf(AtlasSceneState.class, str);
    }

    public AtlasSceneState(String str, int i) {
    }
}
