package com.bytedance.gamecp.cloudgame_impl.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class GamePopupType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GamePopupType[] $VALUES;
    public static final GamePopupType TYPE_DELAY;
    public static final GamePopupType TYPE_PUSH;
    public final int value;

    public static EnumEntries<GamePopupType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GamePopupType[] values() {
        return (GamePopupType[]) $VALUES.clone();
    }

    static {
        GamePopupType gamePopupType = new GamePopupType("TYPE_DELAY", 0, 1);
        TYPE_DELAY = gamePopupType;
        GamePopupType gamePopupType2 = new GamePopupType("TYPE_PUSH", 1, 2);
        TYPE_PUSH = gamePopupType2;
        GamePopupType[] gamePopupTypeArr = {gamePopupType, gamePopupType2};
        $VALUES = gamePopupTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gamePopupTypeArr);
    }

    public static GamePopupType valueOf(String str) {
        return (GamePopupType) Enum.valueOf(GamePopupType.class, str);
    }

    public GamePopupType(String str, int i, int i2) {
        this.value = i2;
    }
}
