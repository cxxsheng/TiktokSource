package com.bytedance.android.livesdk.utils.landscape;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LandscapeScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LandscapeScene[] $VALUES;
    public static final LandscapeScene JUMP;
    public static final LandscapeScene NONE;
    public static final LandscapeScene ROTATE;
    public static final LandscapeScene SLIDE;
    public final int value;

    public static EnumEntries<LandscapeScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LandscapeScene[] values() {
        return (LandscapeScene[]) $VALUES.clone();
    }

    static {
        LandscapeScene landscapeScene = new LandscapeScene("NONE", 0, 0);
        NONE = landscapeScene;
        LandscapeScene landscapeScene2 = new LandscapeScene("ROTATE", 1, 1);
        ROTATE = landscapeScene2;
        LandscapeScene landscapeScene3 = new LandscapeScene("SLIDE", 2, 2);
        SLIDE = landscapeScene3;
        LandscapeScene landscapeScene4 = new LandscapeScene("JUMP", 3, 3);
        JUMP = landscapeScene4;
        LandscapeScene[] landscapeSceneArr = {landscapeScene, landscapeScene2, landscapeScene3, landscapeScene4};
        $VALUES = landscapeSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(landscapeSceneArr);
    }

    public static LandscapeScene valueOf(String str) {
        return (LandscapeScene) Enum.valueOf(LandscapeScene.class, str);
    }

    public LandscapeScene(String str, int i, int i2) {
        this.value = i2;
    }
}
