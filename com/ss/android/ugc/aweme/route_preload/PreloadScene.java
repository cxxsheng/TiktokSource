package com.ss.android.ugc.aweme.route_preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreloadScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadScene[] $VALUES;
    public static final PreloadScene DEEPLINK_EXTERNAL;
    public static final PreloadScene EXECUTE_JUMP;
    public static final PreloadScene PUSH;
    public static final PreloadScene REFLOW_POPUP;

    public static EnumEntries<PreloadScene> getEntries() {
        return $ENTRIES;
    }

    public static PreloadScene[] values() {
        return (PreloadScene[]) $VALUES.clone();
    }

    static {
        PreloadScene preloadScene = new PreloadScene("REFLOW_POPUP", 0);
        REFLOW_POPUP = preloadScene;
        PreloadScene preloadScene2 = new PreloadScene("PUSH", 1);
        PUSH = preloadScene2;
        PreloadScene preloadScene3 = new PreloadScene("DEEPLINK_EXTERNAL", 2);
        DEEPLINK_EXTERNAL = preloadScene3;
        PreloadScene preloadScene4 = new PreloadScene("EXECUTE_JUMP", 3);
        EXECUTE_JUMP = preloadScene4;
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
