package com.bytedance.android.livesdkapi.roomplayer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class PlayerEffectLogLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayerEffectLogLevel[] $VALUES;
    public static final PlayerEffectLogLevel LevelDebug;
    public static final PlayerEffectLogLevel LevelError;
    public static final PlayerEffectLogLevel LevelInfo;
    public static final PlayerEffectLogLevel LevelNone;
    public static final PlayerEffectLogLevel LevelVerbose;
    public static final PlayerEffectLogLevel LevelWarn;

    public static EnumEntries<PlayerEffectLogLevel> getEntries() {
        return $ENTRIES;
    }

    public static PlayerEffectLogLevel[] values() {
        return (PlayerEffectLogLevel[]) $VALUES.clone();
    }

    static {
        PlayerEffectLogLevel playerEffectLogLevel = new PlayerEffectLogLevel("LevelVerbose", 0);
        LevelVerbose = playerEffectLogLevel;
        PlayerEffectLogLevel playerEffectLogLevel2 = new PlayerEffectLogLevel("LevelDebug", 1);
        LevelDebug = playerEffectLogLevel2;
        PlayerEffectLogLevel playerEffectLogLevel3 = new PlayerEffectLogLevel("LevelInfo", 2);
        LevelInfo = playerEffectLogLevel3;
        PlayerEffectLogLevel playerEffectLogLevel4 = new PlayerEffectLogLevel("LevelWarn", 3);
        LevelWarn = playerEffectLogLevel4;
        PlayerEffectLogLevel playerEffectLogLevel5 = new PlayerEffectLogLevel("LevelError", 4);
        LevelError = playerEffectLogLevel5;
        PlayerEffectLogLevel playerEffectLogLevel6 = new PlayerEffectLogLevel("LevelNone", 5);
        LevelNone = playerEffectLogLevel6;
        PlayerEffectLogLevel[] playerEffectLogLevelArr = {playerEffectLogLevel, playerEffectLogLevel2, playerEffectLogLevel3, playerEffectLogLevel4, playerEffectLogLevel5, playerEffectLogLevel6};
        $VALUES = playerEffectLogLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playerEffectLogLevelArr);
    }

    public static PlayerEffectLogLevel valueOf(String str) {
        return (PlayerEffectLogLevel) Enum.valueOf(PlayerEffectLogLevel.class, str);
    }

    public PlayerEffectLogLevel(String str, int i) {
    }
}
