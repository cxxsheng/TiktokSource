package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import X.InterfaceC419230GPe;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AiGenerationTaskQueryScene implements InterfaceC419230GPe {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiGenerationTaskQueryScene[] $VALUES;
    public static final AiGenerationTaskQueryScene AiGenerationTaskQuerySceneDefault;
    public static final AiGenerationTaskQueryScene AiGenerationTaskQuerySceneMultiPerson;
    public final int value;

    public static EnumEntries<AiGenerationTaskQueryScene> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC419230GPe
    public int getValue() {
        return this.value;
    }

    public static AiGenerationTaskQueryScene[] values() {
        return (AiGenerationTaskQueryScene[]) $VALUES.clone();
    }

    static {
        AiGenerationTaskQueryScene aiGenerationTaskQueryScene = new AiGenerationTaskQueryScene("AiGenerationTaskQuerySceneDefault", 0, 0);
        AiGenerationTaskQuerySceneDefault = aiGenerationTaskQueryScene;
        AiGenerationTaskQueryScene aiGenerationTaskQueryScene2 = new AiGenerationTaskQueryScene("AiGenerationTaskQuerySceneMultiPerson", 1, 1);
        AiGenerationTaskQuerySceneMultiPerson = aiGenerationTaskQueryScene2;
        AiGenerationTaskQueryScene[] aiGenerationTaskQuerySceneArr = {aiGenerationTaskQueryScene, aiGenerationTaskQueryScene2};
        $VALUES = aiGenerationTaskQuerySceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiGenerationTaskQuerySceneArr);
    }

    public static AiGenerationTaskQueryScene valueOf(String str) {
        return (AiGenerationTaskQueryScene) Enum.valueOf(AiGenerationTaskQueryScene.class, str);
    }

    public AiGenerationTaskQueryScene(String str, int i, int i2) {
        this.value = i2;
    }
}
