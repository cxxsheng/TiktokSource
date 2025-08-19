package com.ss.android.ugc.aweme.xtab.newtab.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scene[] $VALUES;
    public static final Scene FeedScene;
    public static final Scene LiveTabFullScene;
    public static final Scene LiveTabRevisitScene;
    public static final Scene LiveTabSplitFeedScene;
    public static final Scene LiveTabSplitRevisitScene;
    public final String path;
    public final String sourceType;

    public static EnumEntries<Scene> getEntries() {
        return $ENTRIES;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getSourceType() {
        return this.sourceType;
    }

    public static Scene[] values() {
        return (Scene[]) $VALUES.clone();
    }

    static {
        Scene scene = new Scene("FeedScene", 0, "/webcast/feed/", "origin_feed");
        FeedScene = scene;
        Scene scene2 = new Scene("LiveTabFullScene", 1, "/webcast/feed/live_tab/", "origin_full");
        LiveTabFullScene = scene2;
        Scene scene3 = new Scene("LiveTabRevisitScene", 2, "/webcast/feed/live_tab/", "trigger_revisit");
        LiveTabRevisitScene = scene3;
        Scene scene4 = new Scene("LiveTabSplitFeedScene", 3, "/webcast/feed/live_tab/", "split_feed");
        LiveTabSplitFeedScene = scene4;
        Scene scene5 = new Scene("LiveTabSplitRevisitScene", 4, "/webcast/feed/live_tab/", "split_revisit");
        LiveTabSplitRevisitScene = scene5;
        Scene[] sceneArr = {scene, scene2, scene3, scene4, scene5};
        $VALUES = sceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
    }

    public static Scene valueOf(String str) {
        return (Scene) Enum.valueOf(Scene.class, str);
    }

    public Scene(String str, int i, String str2, String str3) {
        this.path = str2;
        this.sourceType = str3;
    }
}
