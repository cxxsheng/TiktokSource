package com.ss.android.ugc.aweme.profile.cardentry;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scene[] $VALUES;
    public static final Scene ALL_FUNCTION_LAYOUT_DISPLAY;
    public static final Scene ALL_FUNCTION_LAYOUT_NOT_DISPLAY;
    public static final Scene ALL_SERVICE_LAYOUT_DISPLAY;
    public static final Scene ALL_SERVICE_LAYOUT_NOT_DISPLAY;
    public static final Scene FIXED_LAYOUT;

    public static EnumEntries<Scene> getEntries() {
        return $ENTRIES;
    }

    public static Scene[] values() {
        return (Scene[]) $VALUES.clone();
    }

    static {
        Scene scene = new Scene("FIXED_LAYOUT", 0);
        FIXED_LAYOUT = scene;
        Scene scene2 = new Scene("ALL_FUNCTION_LAYOUT_DISPLAY", 1);
        ALL_FUNCTION_LAYOUT_DISPLAY = scene2;
        Scene scene3 = new Scene("ALL_FUNCTION_LAYOUT_NOT_DISPLAY", 2);
        ALL_FUNCTION_LAYOUT_NOT_DISPLAY = scene3;
        Scene scene4 = new Scene("ALL_SERVICE_LAYOUT_DISPLAY", 3);
        ALL_SERVICE_LAYOUT_DISPLAY = scene4;
        Scene scene5 = new Scene("ALL_SERVICE_LAYOUT_NOT_DISPLAY", 4);
        ALL_SERVICE_LAYOUT_NOT_DISPLAY = scene5;
        Scene[] sceneArr = {scene, scene2, scene3, scene4, scene5};
        $VALUES = sceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
    }

    public static Scene valueOf(String str) {
        return (Scene) Enum.valueOf(Scene.class, str);
    }

    public Scene(String str, int i) {
    }
}
