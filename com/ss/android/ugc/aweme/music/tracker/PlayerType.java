package com.ss.android.ugc.aweme.music.tracker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PlayerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayerType[] $VALUES;
    public static final PlayerType MULTI_INSTANCE;
    public static final PlayerType SINGLE_INSTANCE;
    public final String value;

    public static EnumEntries<PlayerType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PlayerType[] values() {
        return (PlayerType[]) $VALUES.clone();
    }

    static {
        PlayerType playerType = new PlayerType("SINGLE_INSTANCE", 0, "single_instance");
        SINGLE_INSTANCE = playerType;
        PlayerType playerType2 = new PlayerType("MULTI_INSTANCE", 1, "multi_instance");
        MULTI_INSTANCE = playerType2;
        PlayerType[] playerTypeArr = {playerType, playerType2};
        $VALUES = playerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playerTypeArr);
    }

    public static PlayerType valueOf(String str) {
        return (PlayerType) Enum.valueOf(PlayerType.class, str);
    }

    public PlayerType(String str, int i, String str2) {
        this.value = str2;
    }
}
