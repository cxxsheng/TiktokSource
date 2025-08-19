package com.ss.android.ugc.aweme.commercialize.coupon.model;

import X.C160Q;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class CouponPayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CouponPayType[] $VALUES;
    public static final C160Q Companion;
    public static final CouponPayType FREE_COUPON;
    public static final CouponPayType PAY_COUPON;
    public final int value;

    public static EnumEntries<CouponPayType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CouponPayType[] values() {
        return (CouponPayType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.160Q] */
    static {
        CouponPayType couponPayType = new CouponPayType("FREE_COUPON", 0, 1);
        FREE_COUPON = couponPayType;
        CouponPayType couponPayType2 = new CouponPayType("PAY_COUPON", 1, 2);
        PAY_COUPON = couponPayType2;
        CouponPayType[] couponPayTypeArr = {couponPayType, couponPayType2};
        $VALUES = couponPayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(couponPayTypeArr);
        Companion = new Object() { // from class: X.160Q
        };
    }

    public static CouponPayType valueOf(String str) {
        return (CouponPayType) Enum.valueOf(CouponPayType.class, str);
    }

    public CouponPayType(String str, int i, int i2) {
        this.value = i2;
    }
}
