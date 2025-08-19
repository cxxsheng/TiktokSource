package com.ss.android.ugc.aweme.profile.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreloadScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadScene[] $VALUES;
    public static final PreloadScene FEED;
    public static final PreloadScene MAIN_PROFILE;
    public static final PreloadScene PROFILE;
    public static final PreloadScene USER_ACTIVITY;

    public static EnumEntries<PreloadScene> getEntries() {
        return $ENTRIES;
    }

    public static PreloadScene[] values() {
        return (PreloadScene[]) $VALUES.clone();
    }

    static {
        PreloadScene preloadScene = new PreloadScene("FEED", 0);
        FEED = preloadScene;
        PreloadScene preloadScene2 = new PreloadScene("PROFILE", 1);
        PROFILE = preloadScene2;
        PreloadScene preloadScene3 = new PreloadScene("USER_ACTIVITY", 2);
        USER_ACTIVITY = preloadScene3;
        PreloadScene preloadScene4 = new PreloadScene("MAIN_PROFILE", 3);
        MAIN_PROFILE = preloadScene4;
        PreloadScene[] preloadSceneArr = {preloadScene, preloadScene2, preloadScene3, preloadScene4};
        $VALUES = preloadSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadSceneArr);
    }

    public static PreloadScene valueOf(String str) {
        return (PreloadScene) Enum.valueOf(PreloadScene.class, str);
    }

    public PreloadScene(String str, int i) {
    }
}
