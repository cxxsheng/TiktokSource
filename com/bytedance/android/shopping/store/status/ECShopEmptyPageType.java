package com.bytedance.android.shopping.store.status;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ECShopEmptyPageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECShopEmptyPageType[] $VALUES;
    public static final ECShopEmptyPageType CLASSIFICATION;
    public static final ECShopEmptyPageType SEARCH_RESULT;

    public static EnumEntries<ECShopEmptyPageType> getEntries() {
        return $ENTRIES;
    }

    public static ECShopEmptyPageType[] values() {
        return (ECShopEmptyPageType[]) $VALUES.clone();
    }

    static {
        ECShopEmptyPageType eCShopEmptyPageType = new ECShopEmptyPageType("CLASSIFICATION", 0);
        CLASSIFICATION = eCShopEmptyPageType;
        ECShopEmptyPageType eCShopEmptyPageType2 = new ECShopEmptyPageType("SEARCH_RESULT", 1);
        SEARCH_RESULT = eCShopEmptyPageType2;
        ECShopEmptyPageType[] eCShopEmptyPageTypeArr = {eCShopEmptyPageType, eCShopEmptyPageType2};
        $VALUES = eCShopEmptyPageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCShopEmptyPageTypeArr);
    }

    public static ECShopEmptyPageType valueOf(String str) {
        return (ECShopEmptyPageType) Enum.valueOf(ECShopEmptyPageType.class, str);
    }

    public ECShopEmptyPageType(String str, int i) {
    }
}
