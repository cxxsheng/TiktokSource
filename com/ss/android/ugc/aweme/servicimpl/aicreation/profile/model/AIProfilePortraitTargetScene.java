package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIProfilePortraitTargetScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIProfilePortraitTargetScene[] $VALUES;
    public static final AIProfilePortraitTargetScene HOMEPAGE;
    public static final AIProfilePortraitTargetScene LORA_HISTORY_PAGE;

    public static EnumEntries<AIProfilePortraitTargetScene> getEntries() {
        return $ENTRIES;
    }

    public static AIProfilePortraitTargetScene[] values() {
        return (AIProfilePortraitTargetScene[]) $VALUES.clone();
    }

    static {
        AIProfilePortraitTargetScene aIProfilePortraitTargetScene = new AIProfilePortraitTargetScene("HOMEPAGE", 0);
        HOMEPAGE = aIProfilePortraitTargetScene;
        AIProfilePortraitTargetScene aIProfilePortraitTargetScene2 = new AIProfilePortraitTargetScene("LORA_HISTORY_PAGE", 1);
        LORA_HISTORY_PAGE = aIProfilePortraitTargetScene2;
        AIProfilePortraitTargetScene[] aIProfilePortraitTargetSceneArr = {aIProfilePortraitTargetScene, aIProfilePortraitTargetScene2};
        $VALUES = aIProfilePortraitTargetSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIProfilePortraitTargetSceneArr);
    }

    public static AIProfilePortraitTargetScene valueOf(String str) {
        return (AIProfilePortraitTargetScene) Enum.valueOf(AIProfilePortraitTargetScene.class, str);
    }

    public AIProfilePortraitTargetScene(String str, int i) {
    }
}
