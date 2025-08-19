package com.ss.android.ugc.aweme.search.ai.specificbiz.scene;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AiContainerScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiContainerScene[] $VALUES;
    public static final AiContainerScene AI_ORIGINAL_PAGE;
    public static final AiContainerScene GENERAL;
    public static final AiContainerScene HUBBLE_FULL_PAGE_GENERAL;
    public static final AiContainerScene HUBBLE_NEW_FEED;
    public static final AiContainerScene MAIN_BOT;
    public static final AiContainerScene VISION_GENERAL_AI;

    public static EnumEntries<AiContainerScene> getEntries() {
        return $ENTRIES;
    }

    public static AiContainerScene[] values() {
        return (AiContainerScene[]) $VALUES.clone();
    }

    static {
        AiContainerScene aiContainerScene = new AiContainerScene("MAIN_BOT", 0);
        MAIN_BOT = aiContainerScene;
        AiContainerScene aiContainerScene2 = new AiContainerScene("GENERAL", 1);
        GENERAL = aiContainerScene2;
        AiContainerScene aiContainerScene3 = new AiContainerScene("HUBBLE_FULL_PAGE_GENERAL", 2);
        HUBBLE_FULL_PAGE_GENERAL = aiContainerScene3;
        AiContainerScene aiContainerScene4 = new AiContainerScene("HUBBLE_NEW_FEED", 3);
        HUBBLE_NEW_FEED = aiContainerScene4;
        AiContainerScene aiContainerScene5 = new AiContainerScene("AI_ORIGINAL_PAGE", 4);
        AI_ORIGINAL_PAGE = aiContainerScene5;
        AiContainerScene aiContainerScene6 = new AiContainerScene("VISION_GENERAL_AI", 5);
        VISION_GENERAL_AI = aiContainerScene6;
        AiContainerScene[] aiContainerSceneArr = {aiContainerScene, aiContainerScene2, aiContainerScene3, aiContainerScene4, aiContainerScene5, aiContainerScene6};
        $VALUES = aiContainerSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiContainerSceneArr);
    }

    public static AiContainerScene valueOf(String str) {
        return (AiContainerScene) Enum.valueOf(AiContainerScene.class, str);
    }

    public AiContainerScene(String str, int i) {
    }
}
