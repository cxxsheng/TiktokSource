package com.ss.android.ugc.aweme.lab.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class DouLabType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DouLabType[] $VALUES;
    public static final DouLabType INNER;
    public static final DouLabType OUTER;

    public static EnumEntries<DouLabType> getEntries() {
        return $ENTRIES;
    }

    public static DouLabType[] values() {
        return (DouLabType[]) $VALUES.clone();
    }

    static {
        DouLabType douLabType = new DouLabType("OUTER", 0);
        OUTER = douLabType;
        DouLabType douLabType2 = new DouLabType("INNER", 1);
        INNER = douLabType2;
        DouLabType[] douLabTypeArr = {douLabType, douLabType2};
        $VALUES = douLabTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(douLabTypeArr);
    }

    public static DouLabType valueOf(String str) {
        return (DouLabType) Enum.valueOf(DouLabType.class, str);
    }

    public DouLabType(String str, int i) {
    }
}
