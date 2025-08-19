package com.bytedance.android.livesdkapi.depend.model.live.gamesticker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class GameStickerOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameStickerOrientation[] $VALUES;
    public static final GameStickerOrientation LANDSCAPE;
    public static final GameStickerOrientation VERTICAL;

    public static EnumEntries<GameStickerOrientation> getEntries() {
        return $ENTRIES;
    }

    public static GameStickerOrientation[] values() {
        return (GameStickerOrientation[]) $VALUES.clone();
    }

    static {
        GameStickerOrientation gameStickerOrientation = new GameStickerOrientation("VERTICAL", 0);
        VERTICAL = gameStickerOrientation;
        GameStickerOrientation gameStickerOrientation2 = new GameStickerOrientation("LANDSCAPE", 1);
        LANDSCAPE = gameStickerOrientation2;
        GameStickerOrientation[] gameStickerOrientationArr = {gameStickerOrientation, gameStickerOrientation2};
        $VALUES = gameStickerOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameStickerOrientationArr);
    }

    public static GameStickerOrientation valueOf(String str) {
        return (GameStickerOrientation) Enum.valueOf(GameStickerOrientation.class, str);
    }

    public GameStickerOrientation(String str, int i) {
    }
}
