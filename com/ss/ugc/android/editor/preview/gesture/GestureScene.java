package com.ss.ugc.android.editor.preview.gesture;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class GestureScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GestureScene[] $VALUES;
    public static final GestureScene ADV;
    public static final GestureScene ADV_FULL;
    public static final GestureScene BRUSH;
    public static final GestureScene DEFAULT;
    public static final GestureScene IM;
    public static final GestureScene NOW;
    public static final GestureScene TRIM_AND_CROP;

    public static EnumEntries<GestureScene> getEntries() {
        return $ENTRIES;
    }

    public static GestureScene[] values() {
        return (GestureScene[]) $VALUES.clone();
    }

    static {
        GestureScene gestureScene = new GestureScene("DEFAULT", 0);
        DEFAULT = gestureScene;
        GestureScene gestureScene2 = new GestureScene("IM", 1);
        IM = gestureScene2;
        GestureScene gestureScene3 = new GestureScene("NOW", 2);
        NOW = gestureScene3;
        GestureScene gestureScene4 = new GestureScene("BRUSH", 3);
        BRUSH = gestureScene4;
        GestureScene gestureScene5 = new GestureScene("ADV", 4);
        ADV = gestureScene5;
        GestureScene gestureScene6 = new GestureScene("ADV_FULL", 5);
        ADV_FULL = gestureScene6;
        GestureScene gestureScene7 = new GestureScene("TRIM_AND_CROP", 6);
        TRIM_AND_CROP = gestureScene7;
        GestureScene[] gestureSceneArr = {gestureScene, gestureScene2, gestureScene3, gestureScene4, gestureScene5, gestureScene6, gestureScene7};
        $VALUES = gestureSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gestureSceneArr);
    }

    public static GestureScene valueOf(String str) {
        return (GestureScene) Enum.valueOf(GestureScene.class, str);
    }

    public GestureScene(String str, int i) {
    }
}
