package com.bytedance.android.shopping.order.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class CouponInfo implements Serializable {

    @SerializedName("amount")
    public final long amount;

    @SerializedName("coupon_name")
    public final String couponName;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("threshold")
    public final String threshold;

    @SerializedName("use_range")
    public final String useRange;

    public final long getAmount() {
        return this.amount;
    }

    public final String getCouponName() {
        return this.couponName;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getThreshold() {
        return this.threshold;
    }

    public final String getUseRange() {
        return this.useRange;
    }

    public CouponInfo() {
        this(0L, "", "", "", 0L);
    }

    public CouponInfo(long j, String str, String str2, String str3, long j2) {
        this.amount = j;
        this.couponName = str;
        this.threshold = str2;
        this.useRange = str3;
        this.endTime = j2;
    }
}
