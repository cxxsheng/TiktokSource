package com.bytedance.locallife.aweme.groupon.guesslike.perf.render_priority;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scene[] $VALUES;
    public static final Scene ALL;
    public static final Scene FIRST_REQUEST;
    public static final Scene LOAD_MORE;
    public static final Scene REFRESH;
    public final String value;

    public static EnumEntries<Scene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static Scene[] values() {
        return (Scene[]) $VALUES.clone();
    }

    static {
        Scene scene = new Scene("ALL", 0, "all");
        ALL = scene;
        Scene scene2 = new Scene("FIRST_REQUEST", 1, "first_request");
        FIRST_REQUEST = scene2;
        Scene scene3 = new Scene("REFRESH", 2, "refresh");
        REFRESH = scene3;
        Scene scene4 = new Scene("LOAD_MORE", 3, "load_more");
        LOAD_MORE = scene4;
        Scene[] sceneArr = {scene, scene2, scene3, scene4};
        $VALUES = sceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
    }

    public static Scene valueOf(String str) {
        return (Scene) Enum.valueOf(Scene.class, str);
    }

    public Scene(String str, int i, String str2) {
        this.value = str2;
    }
}
