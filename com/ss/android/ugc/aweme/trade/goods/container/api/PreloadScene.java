package com.ss.android.ugc.aweme.trade.goods.container.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PreloadScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadScene[] $VALUES;
    public static final PreloadScene ENTER_PAGE;
    public static final PreloadScene FMP_COMPLETE;
    public static final PreloadScene SHOW_ALL_CONTENT;

    public static EnumEntries<PreloadScene> getEntries() {
        return $ENTRIES;
    }

    public static PreloadScene[] values() {
        return (PreloadScene[]) $VALUES.clone();
    }

    static {
        PreloadScene preloadScene = new PreloadScene("FMP_COMPLETE", 0);
        FMP_COMPLETE = preloadScene;
        PreloadScene preloadScene2 = new PreloadScene("SHOW_ALL_CONTENT", 1);
        SHOW_ALL_CONTENT = preloadScene2;
        PreloadScene preloadScene3 = new PreloadScene("ENTER_PAGE", 2);
        ENTER_PAGE = preloadScene3;
        PreloadScene[] preloadSceneArr = {preloadScene, preloadScene2, preloadScene3};
        $VALUES = preloadSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadSceneArr);
    }

    public static PreloadScene valueOf(String str) {
        return (PreloadScene) Enum.valueOf(PreloadScene.class, str);
    }

    public PreloadScene(String str, int i) {
    }
}
