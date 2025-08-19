package com.bytedance.android.xrsdk.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InitScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InitScene[] $VALUES;
    public static final InitScene APP_FIRST_FRAME;
    public static final InitScene JSB;
    public static final InitScene PUSH;
    public static final InitScene UNKNOWN;
    public static final InitScene USER_ACTION;
    public static final InitScene WS_MSG;
    public final int VALUE;

    public static EnumEntries<InitScene> getEntries() {
        return $ENTRIES;
    }

    public final int getVALUE() {
        return this.VALUE;
    }

    public static InitScene[] values() {
        return (InitScene[]) $VALUES.clone();
    }

    static {
        InitScene initScene = new InitScene("UNKNOWN", 0, 0);
        UNKNOWN = initScene;
        InitScene initScene2 = new InitScene("APP_FIRST_FRAME", 1, 1);
        APP_FIRST_FRAME = initScene2;
        InitScene initScene3 = new InitScene("WS_MSG", 2, 2);
        WS_MSG = initScene3;
        InitScene initScene4 = new InitScene("PUSH", 3, 3);
        PUSH = initScene4;
        InitScene initScene5 = new InitScene("USER_ACTION", 4, 4);
        USER_ACTION = initScene5;
        InitScene initScene6 = new InitScene("JSB", 5, 5);
        JSB = initScene6;
        InitScene[] initSceneArr = {initScene, initScene2, initScene3, initScene4, initScene5, initScene6};
        $VALUES = initSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(initSceneArr);
    }

    public static InitScene valueOf(String str) {
        return (InitScene) Enum.valueOf(InitScene.class, str);
    }

    public InitScene(String str, int i, int i2) {
        this.VALUE = i2;
    }
}
