package com.ss.android.ugc.aweme.live.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class AtmosphereDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtmosphereDataType[] $VALUES;
    public static final AtmosphereDataType Default;
    public static final AtmosphereDataType ExclusiveChannel;
    public static final AtmosphereDataType ExclusivePrice;
    public static final AtmosphereDataType Refund;
    public static final AtmosphereDataType Repurchase;
    public static final AtmosphereDataType ReviewCount;
    public static final AtmosphereDataType ReviewRating;
    public static final AtmosphereDataType SoldCount;
    public static final AtmosphereDataType SoldCount30Day;
    public static final AtmosphereDataType Stock;
    public final int value;

    public static EnumEntries<AtmosphereDataType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AtmosphereDataType[] values() {
        return (AtmosphereDataType[]) $VALUES.clone();
    }

    static {
        AtmosphereDataType atmosphereDataType = new AtmosphereDataType("Default", 0, 0);
        Default = atmosphereDataType;
        AtmosphereDataType atmosphereDataType2 = new AtmosphereDataType("SoldCount", 1, 1);
        SoldCount = atmosphereDataType2;
        AtmosphereDataType atmosphereDataType3 = new AtmosphereDataType("Stock", 2, 2);
        Stock = atmosphereDataType3;
        AtmosphereDataType atmosphereDataType4 = new AtmosphereDataType("ExclusivePrice", 3, 3);
        ExclusivePrice = atmosphereDataType4;
        AtmosphereDataType atmosphereDataType5 = new AtmosphereDataType("ExclusiveChannel", 4, 4);
        ExclusiveChannel = atmosphereDataType5;
        AtmosphereDataType atmosphereDataType6 = new AtmosphereDataType("ReviewCount", 5, 5);
        ReviewCount = atmosphereDataType6;
        AtmosphereDataType atmosphereDataType7 = new AtmosphereDataType("SoldCount30Day", 6, 6);
        SoldCount30Day = atmosphereDataType7;
        AtmosphereDataType atmosphereDataType8 = new AtmosphereDataType("Repurchase", 7, 7);
        Repurchase = atmosphereDataType8;
        AtmosphereDataType atmosphereDataType9 = new AtmosphereDataType("ReviewRating", 8, 8);
        ReviewRating = atmosphereDataType9;
        AtmosphereDataType atmosphereDataType10 = new AtmosphereDataType("Refund", 9, 9);
        Refund = atmosphereDataType10;
        AtmosphereDataType[] atmosphereDataTypeArr = {atmosphereDataType, atmosphereDataType2, atmosphereDataType3, atmosphereDataType4, atmosphereDataType5, atmosphereDataType6, atmosphereDataType7, atmosphereDataType8, atmosphereDataType9, atmosphereDataType10};
        $VALUES = atmosphereDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atmosphereDataTypeArr);
    }

    public static AtmosphereDataType valueOf(String str) {
        return (AtmosphereDataType) Enum.valueOf(AtmosphereDataType.class, str);
    }

    public AtmosphereDataType(String str, int i, int i2) {
        this.value = i2;
    }
}
