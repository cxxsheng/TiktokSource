package com.ss.android.ugc.aweme.enterprise.store;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scene[] $VALUES;
    public static final Scene MARKETING_TOOLS_PUBLISH;
    public static final Scene MARKETING_TOOLS_TOAST_ALL;

    public static EnumEntries<Scene> getEntries() {
        return $ENTRIES;
    }

    public static Scene[] values() {
        return (Scene[]) $VALUES.clone();
    }

    static {
        Scene scene = new Scene("MARKETING_TOOLS_TOAST_ALL", 0);
        MARKETING_TOOLS_TOAST_ALL = scene;
        Scene scene2 = new Scene("MARKETING_TOOLS_PUBLISH", 1);
        MARKETING_TOOLS_PUBLISH = scene2;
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
