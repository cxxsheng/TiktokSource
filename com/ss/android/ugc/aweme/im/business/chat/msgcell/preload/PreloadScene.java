package com.ss.android.ugc.aweme.im.business.chat.msgcell.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class PreloadScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadScene[] $VALUES;
    public static final PreloadScene BEFORE_ENTER_CHAT;
    public static final PreloadScene COLD_START;
    public static final PreloadScene ENTER_CHAT;
    public static final PreloadScene ON_TOUCH;
    public static final PreloadScene SESSION_LIST;
    public static final PreloadScene SMART_PREDICT;
    public static final PreloadScene START_ACTIVITY;

    public static EnumEntries<PreloadScene> getEntries() {
        return $ENTRIES;
    }

    public static PreloadScene[] values() {
        return (PreloadScene[]) $VALUES.clone();
    }

    static {
        PreloadScene preloadScene = new PreloadScene("SESSION_LIST", 0);
        SESSION_LIST = preloadScene;
        PreloadScene preloadScene2 = new PreloadScene("BEFORE_ENTER_CHAT", 1);
        BEFORE_ENTER_CHAT = preloadScene2;
        PreloadScene preloadScene3 = new PreloadScene("ENTER_CHAT", 2);
        ENTER_CHAT = preloadScene3;
        PreloadScene preloadScene4 = new PreloadScene("COLD_START", 3);
        COLD_START = preloadScene4;
        PreloadScene preloadScene5 = new PreloadScene("START_ACTIVITY", 4);
        START_ACTIVITY = preloadScene5;
        PreloadScene preloadScene6 = new PreloadScene("ON_TOUCH", 5);
        ON_TOUCH = preloadScene6;
        PreloadScene preloadScene7 = new PreloadScene("SMART_PREDICT", 6);
        SMART_PREDICT = preloadScene7;
        PreloadScene[] preloadSceneArr = {preloadScene, preloadScene2, preloadScene3, preloadScene4, preloadScene5, preloadScene6, preloadScene7};
        $VALUES = preloadSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadSceneArr);
    }

    public static PreloadScene valueOf(String str) {
        return (PreloadScene) Enum.valueOf(PreloadScene.class, str);
    }

    public PreloadScene(String str, int i) {
    }
}
