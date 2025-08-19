package com.bytedance.skity.graphics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class TileMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TileMode[] $VALUES;
    public static final TileMode CLAMP;
    public static final TileMode DECAL;
    public static final TileMode MIRROR;
    public static final TileMode REPEAT;

    public static EnumEntries<TileMode> getEntries() {
        return $ENTRIES;
    }

    public static TileMode[] values() {
        return (TileMode[]) $VALUES.clone();
    }

    static {
        TileMode tileMode = new TileMode("CLAMP", 0);
        CLAMP = tileMode;
        TileMode tileMode2 = new TileMode("REPEAT", 1);
        REPEAT = tileMode2;
        TileMode tileMode3 = new TileMode("MIRROR", 2);
        MIRROR = tileMode3;
        TileMode tileMode4 = new TileMode("DECAL", 3);
        DECAL = tileMode4;
        TileMode[] tileModeArr = {tileMode, tileMode2, tileMode3, tileMode4};
        $VALUES = tileModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tileModeArr);
    }

    public static TileMode valueOf(String str) {
        return (TileMode) Enum.valueOf(TileMode.class, str);
    }

    public TileMode(String str, int i) {
    }
}
