package com.bytedance.android.livesdkapi.depend.model.live.gamesticker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GameStickerSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameStickerSource[] $VALUES;
    public static final GameStickerSource IM;
    public static final GameStickerSource REQUEST;
    public static final GameStickerSource SEI;

    public static EnumEntries<GameStickerSource> getEntries() {
        return $ENTRIES;
    }

    public static GameStickerSource[] values() {
        return (GameStickerSource[]) $VALUES.clone();
    }

    static {
        GameStickerSource gameStickerSource = new GameStickerSource("REQUEST", 0);
        REQUEST = gameStickerSource;
        GameStickerSource gameStickerSource2 = new GameStickerSource("IM", 1);
        IM = gameStickerSource2;
        GameStickerSource gameStickerSource3 = new GameStickerSource("SEI", 2);
        SEI = gameStickerSource3;
        GameStickerSource[] gameStickerSourceArr = {gameStickerSource, gameStickerSource2, gameStickerSource3};
        $VALUES = gameStickerSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameStickerSourceArr);
    }

    public static GameStickerSource valueOf(String str) {
        return (GameStickerSource) Enum.valueOf(GameStickerSource.class, str);
    }

    public GameStickerSource(String str, int i) {
    }
}
