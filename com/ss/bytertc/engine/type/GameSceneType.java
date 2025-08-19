package com.ss.bytertc.engine.type;

/* loaded from: classes.dex */
public enum GameSceneType {
    NORMAL(0),
    THEMEPARK(1);

    public final int value;

    public int value() {
        return this.value;
    }

    public static GameSceneType fromId(int i) {
        for (GameSceneType gameSceneType : values()) {
            if (gameSceneType.value() == i) {
                return gameSceneType;
            }
        }
        return NORMAL;
    }

    GameSceneType(int i) {
        this.value = i;
    }
}
