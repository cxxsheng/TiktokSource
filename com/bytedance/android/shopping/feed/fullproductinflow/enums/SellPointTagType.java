package com.bytedance.android.shopping.feed.fullproductinflow.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class SellPointTagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SellPointTagType[] $VALUES;
    public static final SellPointTagType ATMOSPHERE_TAG;
    public static final SellPointTagType BANNER_TAG;
    public static final SellPointTagType LOGISTICS_TAG;
    public static final SellPointTagType PRICE_TAG;
    public static final SellPointTagType RANK_BOARD;
    public static final SellPointTagType SERVICE_TAG;
    public static final SellPointTagType UN_KNOW;
    public final int type;

    public static EnumEntries<SellPointTagType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SellPointTagType[] values() {
        return (SellPointTagType[]) $VALUES.clone();
    }

    static {
        SellPointTagType sellPointTagType = new SellPointTagType("UN_KNOW", 0, 0);
        UN_KNOW = sellPointTagType;
        SellPointTagType sellPointTagType2 = new SellPointTagType("ATMOSPHERE_TAG", 1, 1);
        ATMOSPHERE_TAG = sellPointTagType2;
        SellPointTagType sellPointTagType3 = new SellPointTagType("BANNER_TAG", 2, 2);
        BANNER_TAG = sellPointTagType3;
        SellPointTagType sellPointTagType4 = new SellPointTagType("SERVICE_TAG", 3, 3);
        SERVICE_TAG = sellPointTagType4;
        SellPointTagType sellPointTagType5 = new SellPointTagType("LOGISTICS_TAG", 4, 4);
        LOGISTICS_TAG = sellPointTagType5;
        SellPointTagType sellPointTagType6 = new SellPointTagType("PRICE_TAG", 5, 5);
        PRICE_TAG = sellPointTagType6;
        SellPointTagType sellPointTagType7 = new SellPointTagType("RANK_BOARD", 6, 100);
        RANK_BOARD = sellPointTagType7;
        SellPointTagType[] sellPointTagTypeArr = {sellPointTagType, sellPointTagType2, sellPointTagType3, sellPointTagType4, sellPointTagType5, sellPointTagType6, sellPointTagType7};
        $VALUES = sellPointTagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sellPointTagTypeArr);
    }

    public static SellPointTagType valueOf(String str) {
        return (SellPointTagType) Enum.valueOf(SellPointTagType.class, str);
    }

    public SellPointTagType(String str, int i, int i2) {
        this.type = i2;
    }
}
