package com.bytedance.android.livesdkapi.depend.model.live.gamesticker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class GameStickerScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameStickerScene[] $VALUES;
    public static final GameStickerScene ENTER;
    public static final GameStickerScene PREVIEW;
    public static final GameStickerScene UNKNOWN;

    public static EnumEntries<GameStickerScene> getEntries() {
        return $ENTRIES;
    }

    public static GameStickerScene[] values() {
        return (GameStickerScene[]) $VALUES.clone();
    }

    static {
        GameStickerScene gameStickerScene = new GameStickerScene("UNKNOWN", 0);
        UNKNOWN = gameStickerScene;
        GameStickerScene gameStickerScene2 = new GameStickerScene("PREVIEW", 1);
        PREVIEW = gameStickerScene2;
        GameStickerScene gameStickerScene3 = new GameStickerScene("ENTER", 2);
        ENTER = gameStickerScene3;
        GameStickerScene[] gameStickerSceneArr = {gameStickerScene, gameStickerScene2, gameStickerScene3};
        $VALUES = gameStickerSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameStickerSceneArr);
    }

    public static GameStickerScene valueOf(String str) {
        return (GameStickerScene) Enum.valueOf(GameStickerScene.class, str);
    }

    public GameStickerScene(String str, int i) {
    }
}
