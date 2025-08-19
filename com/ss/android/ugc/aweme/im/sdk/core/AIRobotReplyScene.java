package com.ss.android.ugc.aweme.im.sdk.core;

import X.C1709050uSy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class AIRobotReplyScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIRobotReplyScene[] $VALUES;
    public static final AIRobotReplyScene AI_ROLE_GROUP;
    public static final AIRobotReplyScene AI_ROLE_SINGLE;
    public static final AIRobotReplyScene AI_ROLE_XIAOHE;
    public static final C1709050uSy Companion;
    public static final AIRobotReplyScene FORMAT_GROUP;
    public static final AIRobotReplyScene FORMAT_SINGLE;
    public static final AIRobotReplyScene GROUP_ASSISTANT_AI;
    public static final AIRobotReplyScene PET_SINGLE_AI;
    public static final AIRobotReplyScene PRIVATE_USE_FORMAT;
    public static final AIRobotReplyScene UNKNOWN;
    public final int value;

    public static EnumEntries<AIRobotReplyScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AIRobotReplyScene[] values() {
        return (AIRobotReplyScene[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0uSy] */
    static {
        AIRobotReplyScene aIRobotReplyScene = new AIRobotReplyScene("FORMAT_SINGLE", 0, 1);
        FORMAT_SINGLE = aIRobotReplyScene;
        AIRobotReplyScene aIRobotReplyScene2 = new AIRobotReplyScene("PRIVATE_USE_FORMAT", 1, 2);
        PRIVATE_USE_FORMAT = aIRobotReplyScene2;
        AIRobotReplyScene aIRobotReplyScene3 = new AIRobotReplyScene("FORMAT_GROUP", 2, 3);
        FORMAT_GROUP = aIRobotReplyScene3;
        AIRobotReplyScene aIRobotReplyScene4 = new AIRobotReplyScene("AI_ROLE_SINGLE", 3, 4);
        AI_ROLE_SINGLE = aIRobotReplyScene4;
        AIRobotReplyScene aIRobotReplyScene5 = new AIRobotReplyScene("AI_ROLE_GROUP", 4, 5);
        AI_ROLE_GROUP = aIRobotReplyScene5;
        AIRobotReplyScene aIRobotReplyScene6 = new AIRobotReplyScene("AI_ROLE_XIAOHE", 5, 6);
        AI_ROLE_XIAOHE = aIRobotReplyScene6;
        AIRobotReplyScene aIRobotReplyScene7 = new AIRobotReplyScene("PET_SINGLE_AI", 6, 7);
        PET_SINGLE_AI = aIRobotReplyScene7;
        AIRobotReplyScene aIRobotReplyScene8 = new AIRobotReplyScene("GROUP_ASSISTANT_AI", 7, 8);
        GROUP_ASSISTANT_AI = aIRobotReplyScene8;
        AIRobotReplyScene aIRobotReplyScene9 = new AIRobotReplyScene("UNKNOWN", 8, -1);
        UNKNOWN = aIRobotReplyScene9;
        AIRobotReplyScene[] aIRobotReplySceneArr = {aIRobotReplyScene, aIRobotReplyScene2, aIRobotReplyScene3, aIRobotReplyScene4, aIRobotReplyScene5, aIRobotReplyScene6, aIRobotReplyScene7, aIRobotReplyScene8, aIRobotReplyScene9};
        $VALUES = aIRobotReplySceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIRobotReplySceneArr);
        Companion = new Object() { // from class: X.0uSy
        };
    }

    public static AIRobotReplyScene valueOf(String str) {
        return (AIRobotReplyScene) Enum.valueOf(AIRobotReplyScene.class, str);
    }

    public AIRobotReplyScene(String str, int i, int i2) {
        this.value = i2;
    }
}
