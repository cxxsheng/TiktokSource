package com.bytedance.android.shopping.buynow.data.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class BuyNowPayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuyNowPayType[] $VALUES;
    public static final BuyNowPayType ALIPAY;
    public static final BuyNowPayType BALANCE;
    public static final BuyNowPayType BYTEPAY;
    public static final BuyNowPayType CARD;
    public static final BuyNowPayType COD;
    public static final BuyNowPayType COMBINE_PAY;
    public static final BuyNowPayType CREDIT;
    public static final BuyNowPayType LARGE_AMOUNT;
    public static final BuyNowPayType NEWCARD;
    public static final BuyNowPayType PAY_AFTER_USE;
    public static final BuyNowPayType QUICK_PAY;
    public static final BuyNowPayType WECHAT;
    public static final BuyNowPayType ZEROBUY;
    public final int type;

    public static EnumEntries<BuyNowPayType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static BuyNowPayType[] values() {
        return (BuyNowPayType[]) $VALUES.clone();
    }

    static {
        BuyNowPayType buyNowPayType = new BuyNowPayType("COD", 0, 0);
        COD = buyNowPayType;
        BuyNowPayType buyNowPayType2 = new BuyNowPayType("WECHAT", 1, 1);
        WECHAT = buyNowPayType2;
        BuyNowPayType buyNowPayType3 = new BuyNowPayType("ALIPAY", 2, 2);
        ALIPAY = buyNowPayType3;
        BuyNowPayType buyNowPayType4 = new BuyNowPayType("CARD", 3, 4);
        CARD = buyNowPayType4;
        BuyNowPayType buyNowPayType5 = new BuyNowPayType("BALANCE", 4, 5);
        BALANCE = buyNowPayType5;
        BuyNowPayType buyNowPayType6 = new BuyNowPayType("ZEROBUY", 5, 7);
        ZEROBUY = buyNowPayType6;
        BuyNowPayType buyNowPayType7 = new BuyNowPayType("CREDIT", 6, 8);
        CREDIT = buyNowPayType7;
        BuyNowPayType buyNowPayType8 = new BuyNowPayType("NEWCARD", 7, 9);
        NEWCARD = buyNowPayType8;
        BuyNowPayType buyNowPayType9 = new BuyNowPayType("BYTEPAY", 8, 10);
        BYTEPAY = buyNowPayType9;
        BuyNowPayType buyNowPayType10 = new BuyNowPayType("PAY_AFTER_USE", 9, 12);
        PAY_AFTER_USE = buyNowPayType10;
        BuyNowPayType buyNowPayType11 = new BuyNowPayType("COMBINE_PAY", 10, 13);
        COMBINE_PAY = buyNowPayType11;
        BuyNowPayType buyNowPayType12 = new BuyNowPayType("QUICK_PAY", 11, 14);
        QUICK_PAY = buyNowPayType12;
        BuyNowPayType buyNowPayType13 = new BuyNowPayType("LARGE_AMOUNT", 12, 17);
        LARGE_AMOUNT = buyNowPayType13;
        BuyNowPayType[] buyNowPayTypeArr = {buyNowPayType, buyNowPayType2, buyNowPayType3, buyNowPayType4, buyNowPayType5, buyNowPayType6, buyNowPayType7, buyNowPayType8, buyNowPayType9, buyNowPayType10, buyNowPayType11, buyNowPayType12, buyNowPayType13};
        $VALUES = buyNowPayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buyNowPayTypeArr);
    }

    public static BuyNowPayType valueOf(String str) {
        return (BuyNowPayType) Enum.valueOf(BuyNowPayType.class, str);
    }

    public BuyNowPayType(String str, int i, int i2) {
        this.type = i2;
    }
}
