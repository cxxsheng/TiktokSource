package com.bytedance.ies.ugc.aweme.dito.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class DitoConstantType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DitoConstantType[] $VALUES;
    public static final DitoConstantType Array;
    public static final DitoConstantType Null;
    public static final DitoConstantType Number;
    public static final DitoConstantType Object;
    public static final DitoConstantType String;
    public final int value;

    public static EnumEntries<DitoConstantType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DitoConstantType[] values() {
        return (DitoConstantType[]) $VALUES.clone();
    }

    static {
        DitoConstantType ditoConstantType = new DitoConstantType("Null", 0, 0);
        Null = ditoConstantType;
        DitoConstantType ditoConstantType2 = new DitoConstantType("String", 1, 1);
        String = ditoConstantType2;
        DitoConstantType ditoConstantType3 = new DitoConstantType("Object", 2, 2);
        Object = ditoConstantType3;
        DitoConstantType ditoConstantType4 = new DitoConstantType("Array", 3, 3);
        Array = ditoConstantType4;
        DitoConstantType ditoConstantType5 = new DitoConstantType("Number", 4, 4);
        Number = ditoConstantType5;
        DitoConstantType[] ditoConstantTypeArr = {ditoConstantType, ditoConstantType2, ditoConstantType3, ditoConstantType4, ditoConstantType5};
        $VALUES = ditoConstantTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ditoConstantTypeArr);
    }

    public static DitoConstantType valueOf(String str) {
        return (DitoConstantType) Enum.valueOf(DitoConstantType.class, str);
    }

    public DitoConstantType(String str, int i, int i2) {
        this.value = i2;
    }
}
