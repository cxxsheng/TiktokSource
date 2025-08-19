package com.ss.android.ugc.aweme.socialrelation.pack;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class PackScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PackScene[] $VALUES;
    public static final PackScene IM;
    public final String sceneValue = "im";

    public static EnumEntries<PackScene> getEntries() {
        return $ENTRIES;
    }

    public final String getSceneValue() {
        return this.sceneValue;
    }

    public static PackScene[] values() {
        return (PackScene[]) $VALUES.clone();
    }

    static {
        PackScene packScene = new PackScene();
        IM = packScene;
        PackScene[] packSceneArr = {packScene};
        $VALUES = packSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(packSceneArr);
    }

    public static PackScene valueOf(String str) {
        return (PackScene) Enum.valueOf(PackScene.class, str);
    }
}
