package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class CouponSetStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CouponSetStatus[] $VALUES;
    public static final CouponSetStatus InOperation;
    public static final CouponSetStatus Invalid;
    public static final CouponSetStatus NotInOperation;
    public final int value;

    public static EnumEntries<CouponSetStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CouponSetStatus[] values() {
        return (CouponSetStatus[]) $VALUES.clone();
    }

    static {
        CouponSetStatus couponSetStatus = new CouponSetStatus("Invalid", 0, 0);
        Invalid = couponSetStatus;
        CouponSetStatus couponSetStatus2 = new CouponSetStatus("NotInOperation", 1, 1);
        NotInOperation = couponSetStatus2;
        CouponSetStatus couponSetStatus3 = new CouponSetStatus("InOperation", 2, 2);
        InOperation = couponSetStatus3;
        CouponSetStatus[] couponSetStatusArr = {couponSetStatus, couponSetStatus2, couponSetStatus3};
        $VALUES = couponSetStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(couponSetStatusArr);
    }

    public static CouponSetStatus valueOf(String str) {
        return (CouponSetStatus) Enum.valueOf(CouponSetStatus.class, str);
    }

    public CouponSetStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
