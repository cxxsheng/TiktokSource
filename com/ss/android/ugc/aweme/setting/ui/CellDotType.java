package com.ss.android.ugc.aweme.setting.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class CellDotType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CellDotType[] $VALUES;
    public static final CellDotType NO_DOT;
    public static final CellDotType NUM_DOT;
    public static final CellDotType SMALL_DOT;
    public final String type;

    public static EnumEntries<CellDotType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static CellDotType[] values() {
        return (CellDotType[]) $VALUES.clone();
    }

    static {
        CellDotType cellDotType = new CellDotType("NO_DOT", 0, "default");
        NO_DOT = cellDotType;
        CellDotType cellDotType2 = new CellDotType("SMALL_DOT", 1, "badage_dot_default");
        SMALL_DOT = cellDotType2;
        CellDotType cellDotType3 = new CellDotType("NUM_DOT", 2, "badage_number");
        NUM_DOT = cellDotType3;
        CellDotType[] cellDotTypeArr = {cellDotType, cellDotType2, cellDotType3};
        $VALUES = cellDotTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cellDotTypeArr);
    }

    public static CellDotType valueOf(String str) {
        return (CellDotType) Enum.valueOf(CellDotType.class, str);
    }

    public CellDotType(String str, int i, String str2) {
        this.type = str2;
    }
}
