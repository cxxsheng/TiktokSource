package com.ss.android.ugc.aweme.aicreation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AILoraScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AILoraScene[] $VALUES;
    public static final AILoraScene AILoraModel;
    public static final AILoraScene AILoraStyle;

    public static EnumEntries<AILoraScene> getEntries() {
        return $ENTRIES;
    }

    public static AILoraScene[] values() {
        return (AILoraScene[]) $VALUES.clone();
    }

    static {
        AILoraScene aILoraScene = new AILoraScene("AILoraModel", 0);
        AILoraModel = aILoraScene;
        AILoraScene aILoraScene2 = new AILoraScene("AILoraStyle", 1);
        AILoraStyle = aILoraScene2;
        AILoraScene[] aILoraSceneArr = {aILoraScene, aILoraScene2};
        $VALUES = aILoraSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aILoraSceneArr);
    }

    public static AILoraScene valueOf(String str) {
        return (AILoraScene) Enum.valueOf(AILoraScene.class, str);
    }

    public AILoraScene(String str, int i) {
    }
}
