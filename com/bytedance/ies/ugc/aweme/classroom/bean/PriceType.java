package com.bytedance.ies.ugc.aweme.classroom.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PriceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PriceType[] $VALUES;
    public static final PriceType Coupon;
    public static final PriceType Default;
    public static final PriceType SecKill;
    public final int value;

    public static EnumEntries<PriceType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PriceType[] values() {
        return (PriceType[]) $VALUES.clone();
    }

    static {
        PriceType priceType = new PriceType("Default", 0, 0);
        Default = priceType;
        PriceType priceType2 = new PriceType("Coupon", 1, 1);
        Coupon = priceType2;
        PriceType priceType3 = new PriceType("SecKill", 2, 2);
        SecKill = priceType3;
        PriceType[] priceTypeArr = {priceType, priceType2, priceType3};
        $VALUES = priceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(priceTypeArr);
    }

    public static PriceType valueOf(String str) {
        return (PriceType) Enum.valueOf(PriceType.class, str);
    }

    public PriceType(String str, int i, int i2) {
        this.value = i2;
    }
}
