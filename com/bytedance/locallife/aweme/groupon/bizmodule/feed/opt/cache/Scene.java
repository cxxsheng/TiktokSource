package com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scene[] $VALUES;
    public static final Scene BACK_TO_TOP;
    public static final Scene FEEDS_LOADMORE;
    public static final Scene FEEDS_REFRESH;
    public static final Scene FEEDS_SCROLL_IDLE;
    public static final Scene FEEDS_SCROLL_ING;
    public static final Scene FMP_COMPLETE;
    public static final Scene RELEASE_BACK_TO_FEED;
    public static final Scene RETURN_BACK;

    public static EnumEntries<Scene> getEntries() {
        return $ENTRIES;
    }

    public static Scene[] values() {
        return (Scene[]) $VALUES.clone();
    }

    static {
        Scene scene = new Scene("FMP_COMPLETE", 0);
        FMP_COMPLETE = scene;
        Scene scene2 = new Scene("FEEDS_REFRESH", 1);
        FEEDS_REFRESH = scene2;
        Scene scene3 = new Scene("FEEDS_LOADMORE", 2);
        FEEDS_LOADMORE = scene3;
        Scene scene4 = new Scene("BACK_TO_TOP", 3);
        BACK_TO_TOP = scene4;
        Scene scene5 = new Scene("RETURN_BACK", 4);
        RETURN_BACK = scene5;
        Scene scene6 = new Scene("FEEDS_SCROLL_IDLE", 5);
        FEEDS_SCROLL_IDLE = scene6;
        Scene scene7 = new Scene("FEEDS_SCROLL_ING", 6);
        FEEDS_SCROLL_ING = scene7;
        Scene scene8 = new Scene("RELEASE_BACK_TO_FEED", 7);
        RELEASE_BACK_TO_FEED = scene8;
        Scene[] sceneArr = {scene, scene2, scene3, scene4, scene5, scene6, scene7, scene8};
        $VALUES = sceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
    }

    public static Scene valueOf(String str) {
        return (Scene) Enum.valueOf(Scene.class, str);
    }

    public Scene(String str, int i) {
    }
}
