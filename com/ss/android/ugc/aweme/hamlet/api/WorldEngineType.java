package com.ss.android.ugc.aweme.hamlet.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class WorldEngineType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WorldEngineType[] $VALUES;
    public static final WorldEngineType CLOUD_GAME;
    public static final WorldEngineType NATIVE;
    public static final WorldEngineType NONE;
    public final String value;

    public static EnumEntries<WorldEngineType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static WorldEngineType[] values() {
        return (WorldEngineType[]) $VALUES.clone();
    }

    static {
        WorldEngineType worldEngineType = new WorldEngineType("NONE", 0, "none");
        NONE = worldEngineType;
        WorldEngineType worldEngineType2 = new WorldEngineType("NATIVE", 1, "native");
        NATIVE = worldEngineType2;
        WorldEngineType worldEngineType3 = new WorldEngineType("CLOUD_GAME", 2, "cloud_game");
        CLOUD_GAME = worldEngineType3;
        WorldEngineType[] worldEngineTypeArr = {worldEngineType, worldEngineType2, worldEngineType3};
        $VALUES = worldEngineTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(worldEngineTypeArr);
    }

    public static WorldEngineType valueOf(String str) {
        return (WorldEngineType) Enum.valueOf(WorldEngineType.class, str);
    }

    public WorldEngineType(String str, int i, String str2) {
        this.value = str2;
    }
}
