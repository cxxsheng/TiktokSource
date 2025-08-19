package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECCommonCardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECCommonCardType[] $VALUES;
    public static final ECCommonCardType LIVE = new ECCommonCardType("LIVE", 0, 1);
    public static final ECCommonCardType PRODUCT = new ECCommonCardType("PRODUCT", 1, 2);
    public static final ECCommonCardType SHOP = new ECCommonCardType("SHOP", 2, 12);
    public final int value;

    public static final /* synthetic */ ECCommonCardType[] $values() {
        return new ECCommonCardType[]{LIVE, PRODUCT, SHOP};
    }

    public static EnumEntries<ECCommonCardType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ECCommonCardType[] values() {
        return (ECCommonCardType[]) $VALUES.clone();
    }

    static {
        ECCommonCardType[] eCCommonCardTypeArr$values = $values();
        $VALUES = eCCommonCardTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(eCCommonCardTypeArr$values);
    }

    public static ECCommonCardType valueOf(String str) {
        return (ECCommonCardType) Enum.valueOf(ECCommonCardType.class, str);
    }

    public ECCommonCardType(String str, int i, int i2) {
        this.value = i2;
    }
}
