package com.bytedance.ies.ugc.aweme.classroom.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CheckConditionScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CheckConditionScene[] $VALUES;
    public static final CheckConditionScene FINISH_LEARNING;
    public static final CheckConditionScene LEAVE_AWEME_CLASS;
    public final int scene;

    public static EnumEntries<CheckConditionScene> getEntries() {
        return $ENTRIES;
    }

    public final int getScene() {
        return this.scene;
    }

    public static CheckConditionScene[] values() {
        return (CheckConditionScene[]) $VALUES.clone();
    }

    static {
        CheckConditionScene checkConditionScene = new CheckConditionScene("LEAVE_AWEME_CLASS", 0, 1);
        LEAVE_AWEME_CLASS = checkConditionScene;
        CheckConditionScene checkConditionScene2 = new CheckConditionScene("FINISH_LEARNING", 1, 2);
        FINISH_LEARNING = checkConditionScene2;
        CheckConditionScene[] checkConditionSceneArr = {checkConditionScene, checkConditionScene2};
        $VALUES = checkConditionSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(checkConditionSceneArr);
    }

    public static CheckConditionScene valueOf(String str) {
        return (CheckConditionScene) Enum.valueOf(CheckConditionScene.class, str);
    }

    public CheckConditionScene(String str, int i, int i2) {
        this.scene = i2;
    }
}
