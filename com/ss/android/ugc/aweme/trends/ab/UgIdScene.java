package com.ss.android.ugc.aweme.trends.ab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class UgIdScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UgIdScene[] $VALUES;
    public static final UgIdScene MUSIC;
    public static final UgIdScene TRENDS;

    public static EnumEntries<UgIdScene> getEntries() {
        return $ENTRIES;
    }

    public static UgIdScene[] values() {
        return (UgIdScene[]) $VALUES.clone();
    }

    static {
        UgIdScene ugIdScene = new UgIdScene("MUSIC", 0);
        MUSIC = ugIdScene;
        UgIdScene ugIdScene2 = new UgIdScene("TRENDS", 1);
        TRENDS = ugIdScene2;
        UgIdScene[] ugIdSceneArr = {ugIdScene, ugIdScene2};
        $VALUES = ugIdSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ugIdSceneArr);
    }

    public static UgIdScene valueOf(String str) {
        return (UgIdScene) Enum.valueOf(UgIdScene.class, str);
    }

    public UgIdScene(String str, int i) {
    }
}
