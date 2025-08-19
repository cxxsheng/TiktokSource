package com.bytedance.android.shopping.buynow.data.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class GoodsType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GoodsType[] $VALUES;
    public static final GoodsType AUCTION;
    public static final GoodsType DEPOSITGOODDepositGood;
    public static final GoodsType NORMALGOOD;
    public static final GoodsType REFUEL;
    public static final GoodsType TAILGOOD;
    public final int type;

    public static EnumEntries<GoodsType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static GoodsType[] values() {
        return (GoodsType[]) $VALUES.clone();
    }

    static {
        GoodsType goodsType = new GoodsType("NORMALGOOD", 0, 0);
        NORMALGOOD = goodsType;
        GoodsType goodsType2 = new GoodsType("DEPOSITGOODDepositGood", 1, 1);
        DEPOSITGOODDepositGood = goodsType2;
        GoodsType goodsType3 = new GoodsType("TAILGOOD", 2, 2);
        TAILGOOD = goodsType3;
        GoodsType goodsType4 = new GoodsType("REFUEL", 3, 3);
        REFUEL = goodsType4;
        GoodsType goodsType5 = new GoodsType("AUCTION", 4, 4);
        AUCTION = goodsType5;
        GoodsType[] goodsTypeArr = {goodsType, goodsType2, goodsType3, goodsType4, goodsType5};
        $VALUES = goodsTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(goodsTypeArr);
    }

    public static GoodsType valueOf(String str) {
        return (GoodsType) Enum.valueOf(GoodsType.class, str);
    }

    public GoodsType(String str, int i, int i2) {
        this.type = i2;
    }
}
