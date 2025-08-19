package com.ss.android.ugc.aweme.aicreation.lora;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AITaskDeleteScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AITaskDeleteScene[] $VALUES;
    public static final AITaskDeleteScene Draft;
    public static final AITaskDeleteScene EditPage;
    public static final AITaskDeleteScene Loading;
    public static final AITaskDeleteScene LoraHistory;
    public static final AITaskDeleteScene PUBLISH;
    public final int value;

    public static EnumEntries<AITaskDeleteScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AITaskDeleteScene[] values() {
        return (AITaskDeleteScene[]) $VALUES.clone();
    }

    static {
        AITaskDeleteScene aITaskDeleteScene = new AITaskDeleteScene("Loading", 0, 1);
        Loading = aITaskDeleteScene;
        AITaskDeleteScene aITaskDeleteScene2 = new AITaskDeleteScene("Draft", 1, 2);
        Draft = aITaskDeleteScene2;
        AITaskDeleteScene aITaskDeleteScene3 = new AITaskDeleteScene("LoraHistory", 2, 3);
        LoraHistory = aITaskDeleteScene3;
        AITaskDeleteScene aITaskDeleteScene4 = new AITaskDeleteScene("EditPage", 3, 4);
        EditPage = aITaskDeleteScene4;
        AITaskDeleteScene aITaskDeleteScene5 = new AITaskDeleteScene("PUBLISH", 4, 5);
        PUBLISH = aITaskDeleteScene5;
        AITaskDeleteScene[] aITaskDeleteSceneArr = {aITaskDeleteScene, aITaskDeleteScene2, aITaskDeleteScene3, aITaskDeleteScene4, aITaskDeleteScene5};
        $VALUES = aITaskDeleteSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aITaskDeleteSceneArr);
    }

    public static AITaskDeleteScene valueOf(String str) {
        return (AITaskDeleteScene) Enum.valueOf(AITaskDeleteScene.class, str);
    }

    public AITaskDeleteScene(String str, int i, int i2) {
        this.value = i2;
    }
}
