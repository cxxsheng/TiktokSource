package com.ss.android.ugc.aweme.api.tab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes42.dex */
public interface IEnterTabPredict {
    void LJJII(SCENE scene);

    SCENE[] LJJIIJ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SCENE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SCENE[] $VALUES;
        public static final SCENE SCENE_AFTER_FORMER_PAGE_STOP;
        public static final SCENE SCENE_BEFORE_FORMER_PAGE_STOP;
        public static final SCENE SCENE_KEY_DOWN;
        public static final SCENE SCENE_ON_PAGE_SCROLL_START;
        public static final SCENE SCENE_ON_PAGE_SCROLL_START_LOADING_OFFSET;

        public static EnumEntries<SCENE> getEntries() {
            return $ENTRIES;
        }

        public static SCENE[] values() {
            return (SCENE[]) $VALUES.clone();
        }

        static {
            SCENE scene = new SCENE("SCENE_KEY_DOWN", 0);
            SCENE_KEY_DOWN = scene;
            SCENE scene2 = new SCENE("SCENE_BEFORE_FORMER_PAGE_STOP", 1);
            SCENE_BEFORE_FORMER_PAGE_STOP = scene2;
            SCENE scene3 = new SCENE("SCENE_AFTER_FORMER_PAGE_STOP", 2);
            SCENE_AFTER_FORMER_PAGE_STOP = scene3;
            SCENE scene4 = new SCENE("SCENE_ON_PAGE_SCROLL_START", 3);
            SCENE_ON_PAGE_SCROLL_START = scene4;
            SCENE scene5 = new SCENE("SCENE_ON_PAGE_SCROLL_START_LOADING_OFFSET", 4);
            SCENE_ON_PAGE_SCROLL_START_LOADING_OFFSET = scene5;
            SCENE[] sceneArr = {scene, scene2, scene3, scene4, scene5};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static SCENE valueOf(String str) {
            return (SCENE) Enum.valueOf(SCENE.class, str);
        }

        public SCENE(String str, int i) {
        }
    }
}
