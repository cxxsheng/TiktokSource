package com.bytedance.android.shopping.sku.common.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class SkuAbilityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkuAbilityType[] $VALUES;
    public static final SkuAbilityType BUYNOW;
    public static final SkuAbilityType SKU;
    public final String value;

    public static EnumEntries<SkuAbilityType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SkuAbilityType[] values() {
        return (SkuAbilityType[]) $VALUES.clone();
    }

    static {
        SkuAbilityType skuAbilityType = new SkuAbilityType("SKU", 0, "sku");
        SKU = skuAbilityType;
        SkuAbilityType skuAbilityType2 = new SkuAbilityType("BUYNOW", 1, "ultimate_buy");
        BUYNOW = skuAbilityType2;
        SkuAbilityType[] skuAbilityTypeArr = {skuAbilityType, skuAbilityType2};
        $VALUES = skuAbilityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skuAbilityTypeArr);
    }

    public static SkuAbilityType valueOf(String str) {
        return (SkuAbilityType) Enum.valueOf(SkuAbilityType.class, str);
    }

    public SkuAbilityType(String str, int i, String str2) {
        this.value = str2;
    }
}
