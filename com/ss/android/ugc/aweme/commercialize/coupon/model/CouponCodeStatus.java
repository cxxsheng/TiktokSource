package com.ss.android.ugc.aweme.commercialize.coupon.model;

/* loaded from: classes38.dex */
public enum CouponCodeStatus {
    StatusUnReceived(0),
    StatusValid(1),
    StatusRedeemed(2),
    StatusExpired(3),
    StatusInvalid(4),
    StatusRefunded(6);

    public final int value;

    public static CouponCodeStatus getStatus(int i) {
        for (CouponCodeStatus couponCodeStatus : values()) {
            if (couponCodeStatus.value == i) {
                return couponCodeStatus;
            }
        }
        return StatusValid;
    }

    CouponCodeStatus(int i) {
        this.value = i;
    }
}
