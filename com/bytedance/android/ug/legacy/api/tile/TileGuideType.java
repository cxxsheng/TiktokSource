package com.bytedance.android.ug.legacy.api.tile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class TileGuideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TileGuideType[] $VALUES;
    public static final TileGuideType SCAN;
    public static final TileGuideType SCAN_OBJECT;
    public static final TileGuideType SEARCH;

    public static EnumEntries<TileGuideType> getEntries() {
        return $ENTRIES;
    }

    public static TileGuideType[] values() {
        return (TileGuideType[]) $VALUES.clone();
    }

    static {
        TileGuideType tileGuideType = new TileGuideType("SCAN", 0);
        SCAN = tileGuideType;
        TileGuideType tileGuideType2 = new TileGuideType("SCAN_OBJECT", 1);
        SCAN_OBJECT = tileGuideType2;
        TileGuideType tileGuideType3 = new TileGuideType("SEARCH", 2);
        SEARCH = tileGuideType3;
        TileGuideType[] tileGuideTypeArr = {tileGuideType, tileGuideType2, tileGuideType3};
        $VALUES = tileGuideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tileGuideTypeArr);
    }

    public static TileGuideType valueOf(String str) {
        return (TileGuideType) Enum.valueOf(TileGuideType.class, str);
    }

    public TileGuideType(String str, int i) {
    }
}
