package com.bytedance.android.shopping.skubuy.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PayType[] $VALUES;
    public static final PayType ALIPAY;
    public static final PayType BALANCE;
    public static final PayType BYTEPAY;
    public static final PayType CARD;
    public static final PayType COD;
    public static final PayType COMBINE_PAY;
    public static final PayType CREDIT;
    public static final PayType LARGE_AMOUNT;
    public static final PayType NEWCARD;
    public static final PayType PAY_AFTER_USE;
    public static final PayType QUICK_PAY;
    public static final PayType WECHAT;
    public static final PayType ZEROBUY;
    public final int rawValue;

    public static EnumEntries<PayType> getEntries() {
        return $ENTRIES;
    }

    public final int getRawValue() {
        return this.rawValue;
    }

    public static PayType[] values() {
        return (PayType[]) $VALUES.clone();
    }

    static {
        PayType payType = new PayType("COD", 0, 0);
        COD = payType;
        PayType payType2 = new PayType("WECHAT", 1, 1);
        WECHAT = payType2;
        PayType payType3 = new PayType("ALIPAY", 2, 2);
        ALIPAY = payType3;
        PayType payType4 = new PayType("CARD", 3, 4);
        CARD = payType4;
        PayType payType5 = new PayType("BALANCE", 4, 5);
        BALANCE = payType5;
        PayType payType6 = new PayType("ZEROBUY", 5, 7);
        ZEROBUY = payType6;
        PayType payType7 = new PayType("CREDIT", 6, 8);
        CREDIT = payType7;
        PayType payType8 = new PayType("NEWCARD", 7, 9);
        NEWCARD = payType8;
        PayType payType9 = new PayType("BYTEPAY", 8, 10);
        BYTEPAY = payType9;
        PayType payType10 = new PayType("PAY_AFTER_USE", 9, 12);
        PAY_AFTER_USE = payType10;
        PayType payType11 = new PayType("COMBINE_PAY", 10, 13);
        COMBINE_PAY = payType11;
        PayType payType12 = new PayType("QUICK_PAY", 11, 14);
        QUICK_PAY = payType12;
        PayType payType13 = new PayType("LARGE_AMOUNT", 12, 17);
        LARGE_AMOUNT = payType13;
        PayType[] payTypeArr = {payType, payType2, payType3, payType4, payType5, payType6, payType7, payType8, payType9, payType10, payType11, payType12, payType13};
        $VALUES = payTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(payTypeArr);
    }

    public static PayType valueOf(String str) {
        return (PayType) Enum.valueOf(PayType.class, str);
    }

    public PayType(String str, int i, int i2) {
        this.rawValue = i2;
    }
}
