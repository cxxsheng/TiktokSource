package com.bytedance.android.shopping.buynow.data.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class BuyNowShape {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuyNowShape[] $VALUES;
    public static final BuyNowShape AUCTION;
    public static final BuyNowShape DEFAULT;
    public static final BuyNowShape DIRECT;
    public static final BuyNowShape FINAL;
    public static final BuyNowShape HALF;
    public static final BuyNowShape RECHARGE;
    public static final BuyNowShape REFUEL;
    public static final BuyNowShape SUPERMARKET_HOUR;
    public static final BuyNowShape ZERO_BUY;
    public final int shape;

    public static EnumEntries<BuyNowShape> getEntries() {
        return $ENTRIES;
    }

    public final int getShape() {
        return this.shape;
    }

    public static BuyNowShape[] values() {
        return (BuyNowShape[]) $VALUES.clone();
    }

    static {
        BuyNowShape buyNowShape = new BuyNowShape("DEFAULT", 0, 0);
        DEFAULT = buyNowShape;
        BuyNowShape buyNowShape2 = new BuyNowShape("HALF", 1, 1);
        HALF = buyNowShape2;
        BuyNowShape buyNowShape3 = new BuyNowShape("FINAL", 2, 2);
        FINAL = buyNowShape3;
        BuyNowShape buyNowShape4 = new BuyNowShape("ZERO_BUY", 3, 3);
        ZERO_BUY = buyNowShape4;
        BuyNowShape buyNowShape5 = new BuyNowShape("REFUEL", 4, 4);
        REFUEL = buyNowShape5;
        BuyNowShape buyNowShape6 = new BuyNowShape("AUCTION", 5, 5);
        AUCTION = buyNowShape6;
        BuyNowShape buyNowShape7 = new BuyNowShape("DIRECT", 6, 6);
        DIRECT = buyNowShape7;
        BuyNowShape buyNowShape8 = new BuyNowShape("SUPERMARKET_HOUR", 7, 8);
        SUPERMARKET_HOUR = buyNowShape8;
        BuyNowShape buyNowShape9 = new BuyNowShape("RECHARGE", 8, 9);
        RECHARGE = buyNowShape9;
        BuyNowShape[] buyNowShapeArr = {buyNowShape, buyNowShape2, buyNowShape3, buyNowShape4, buyNowShape5, buyNowShape6, buyNowShape7, buyNowShape8, buyNowShape9};
        $VALUES = buyNowShapeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buyNowShapeArr);
    }

    public static BuyNowShape valueOf(String str) {
        return (BuyNowShape) Enum.valueOf(BuyNowShape.class, str);
    }

    public BuyNowShape(String str, int i, int i2) {
        this.shape = i2;
    }
}
