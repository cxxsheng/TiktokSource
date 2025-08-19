package com.ss.bytertc.engine.type;

/* loaded from: classes.dex */
public enum GameRoomType {
    TEAM(0),
    WORLD(1);

    public final int value;

    public int value() {
        return this.value;
    }

    public static GameRoomType fromId(int i) {
        for (GameRoomType gameRoomType : values()) {
            if (gameRoomType.value() == i) {
                return gameRoomType;
            }
        }
        return TEAM;
    }

    GameRoomType(int i) {
        this.value = i;
    }
}
