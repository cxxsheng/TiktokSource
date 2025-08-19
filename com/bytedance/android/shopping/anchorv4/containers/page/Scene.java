package com.bytedance.android.shopping.anchorv4.containers.page;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scene[] $VALUES;
    public static final Scene FULL;
    public static final Scene HALF;

    public static EnumEntries<Scene> getEntries() {
        return $ENTRIES;
    }

    public static Scene[] values() {
        return (Scene[]) $VALUES.clone();
    }

    static {
        Scene scene = new Scene("HALF", 0);
        HALF = scene;
        Scene scene2 = new Scene("FULL", 1);
        FULL = scene2;
        Scene[] sceneArr = {scene, scene2};
        $VALUES = sceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
    }

    public static Scene valueOf(String str) {
        return (Scene) Enum.valueOf(Scene.class, str);
    }

    public Scene(String str, int i) {
    }
}
