package com.ss.android.ugc.aweme.flux.component;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SceneType[] $VALUES;
    public static final SceneType FORCE;
    public static final SceneType NORMAL;

    public static EnumEntries<SceneType> getEntries() {
        return $ENTRIES;
    }

    public static SceneType[] values() {
        return (SceneType[]) $VALUES.clone();
    }

    static {
        SceneType sceneType = new SceneType("NORMAL", 0);
        NORMAL = sceneType;
        SceneType sceneType2 = new SceneType("FORCE", 1);
        FORCE = sceneType2;
        SceneType[] sceneTypeArr = {sceneType, sceneType2};
        $VALUES = sceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneTypeArr);
    }

    public static SceneType valueOf(String str) {
        return (SceneType) Enum.valueOf(SceneType.class, str);
    }

    public SceneType(String str, int i) {
    }
}
