package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.type.GameRoomType;
import com.ss.bytertc.engine.type.GameSceneType;

/* loaded from: classes.dex */
public class GameRoomConfig {
    public GameRoomType gameRoomType;
    public GameSceneType gameSceneType;

    public int getGameRoomType() {
        return this.gameRoomType.value();
    }

    public int getGameSceneType() {
        return this.gameSceneType.value();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameRoomConfig{gameRoomType=");
        sb.append(this.gameRoomType);
        sb.append(", gameSceneType=");
        sb.append(this.gameSceneType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public GameRoomConfig(GameRoomType gameRoomType, GameSceneType gameSceneType) {
        this.gameRoomType = gameRoomType;
        this.gameSceneType = gameSceneType;
    }
}
