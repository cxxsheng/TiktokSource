package com.bytedance.android.shopping.anchorv4.dto.meta;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SupermarketType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SupermarketType[] $VALUES;
    public static final SupermarketType TYPE_POP;
    public static final SupermarketType TYPE_RETAIL;
    public final int type;

    public static EnumEntries<SupermarketType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SupermarketType[] values() {
        return (SupermarketType[]) $VALUES.clone();
    }

    static {
        SupermarketType supermarketType = new SupermarketType("TYPE_POP", 0, 1);
        TYPE_POP = supermarketType;
        SupermarketType supermarketType2 = new SupermarketType("TYPE_RETAIL", 1, 2);
        TYPE_RETAIL = supermarketType2;
        SupermarketType[] supermarketTypeArr = {supermarketType, supermarketType2};
        $VALUES = supermarketTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(supermarketTypeArr);
    }

    public static SupermarketType valueOf(String str) {
        return (SupermarketType) Enum.valueOf(SupermarketType.class, str);
    }

    public SupermarketType(String str, int i, int i2) {
        this.type = i2;
    }
}
