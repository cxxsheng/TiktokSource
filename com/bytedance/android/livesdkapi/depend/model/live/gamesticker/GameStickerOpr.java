package com.bytedance.android.livesdkapi.depend.model.live.gamesticker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class GameStickerOpr {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameStickerOpr[] $VALUES;
    public static final GameStickerOpr CREATE;
    public static final GameStickerOpr DESTROY;
    public static final GameStickerOpr REFRESH;
    public static final GameStickerOpr UNKNOWN;

    public static EnumEntries<GameStickerOpr> getEntries() {
        return $ENTRIES;
    }

    public static GameStickerOpr[] values() {
        return (GameStickerOpr[]) $VALUES.clone();
    }

    static {
        GameStickerOpr gameStickerOpr = new GameStickerOpr("UNKNOWN", 0);
        UNKNOWN = gameStickerOpr;
        GameStickerOpr gameStickerOpr2 = new GameStickerOpr("CREATE", 1);
        CREATE = gameStickerOpr2;
        GameStickerOpr gameStickerOpr3 = new GameStickerOpr("REFRESH", 2);
        REFRESH = gameStickerOpr3;
        GameStickerOpr gameStickerOpr4 = new GameStickerOpr("DESTROY", 3);
        DESTROY = gameStickerOpr4;
        GameStickerOpr[] gameStickerOprArr = {gameStickerOpr, gameStickerOpr2, gameStickerOpr3, gameStickerOpr4};
        $VALUES = gameStickerOprArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameStickerOprArr);
    }

    public static GameStickerOpr valueOf(String str) {
        return (GameStickerOpr) Enum.valueOf(GameStickerOpr.class, str);
    }

    public GameStickerOpr(String str, int i) {
    }
}
