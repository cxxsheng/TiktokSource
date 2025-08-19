package com.bytedance.skity.graphics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class FillType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FillType[] $VALUES;
    public static final FillType EvenOdd;
    public static final FillType Winding;

    public static EnumEntries<FillType> getEntries() {
        return $ENTRIES;
    }

    public static FillType[] values() {
        return (FillType[]) $VALUES.clone();
    }

    static {
        FillType fillType = new FillType("Winding", 0);
        Winding = fillType;
        FillType fillType2 = new FillType("EvenOdd", 1);
        EvenOdd = fillType2;
        FillType[] fillTypeArr = {fillType, fillType2};
        $VALUES = fillTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fillTypeArr);
    }

    public static FillType valueOf(String str) {
        return (FillType) Enum.valueOf(FillType.class, str);
    }

    public FillType(String str, int i) {
    }
}
