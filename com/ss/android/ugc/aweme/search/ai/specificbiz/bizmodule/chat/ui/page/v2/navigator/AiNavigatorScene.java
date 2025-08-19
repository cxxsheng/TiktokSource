package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AiNavigatorScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiNavigatorScene[] $VALUES;
    public static final AiNavigatorScene CHAT;
    public static final AiNavigatorScene SHARE;
    public static final AiNavigatorScene SPLIT;

    public static EnumEntries<AiNavigatorScene> getEntries() {
        return $ENTRIES;
    }

    public static AiNavigatorScene[] values() {
        return (AiNavigatorScene[]) $VALUES.clone();
    }

    static {
        AiNavigatorScene aiNavigatorScene = new AiNavigatorScene("CHAT", 0);
        CHAT = aiNavigatorScene;
        AiNavigatorScene aiNavigatorScene2 = new AiNavigatorScene("SPLIT", 1);
        SPLIT = aiNavigatorScene2;
        AiNavigatorScene aiNavigatorScene3 = new AiNavigatorScene("SHARE", 2);
        SHARE = aiNavigatorScene3;
        AiNavigatorScene[] aiNavigatorSceneArr = {aiNavigatorScene, aiNavigatorScene2, aiNavigatorScene3};
        $VALUES = aiNavigatorSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiNavigatorSceneArr);
    }

    public static AiNavigatorScene valueOf(String str) {
        return (AiNavigatorScene) Enum.valueOf(AiNavigatorScene.class, str);
    }

    public AiNavigatorScene(String str, int i) {
    }
}
