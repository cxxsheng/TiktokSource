package com.ss.android.ugc.aweme.feed.model.coupon;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class Coupon implements Serializable {

    @SerializedName("count_down")
    public final Long countDown;

    @SerializedName("coupon_id")
    public final Long couponId;

    @SerializedName("status")
    public final Integer status;

    public final Coupon copy(Long l, Long l2, Integer num) {
        return new Coupon(l, l2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Coupon)) {
            return false;
        }
        Coupon coupon = (Coupon) obj;
        return Intrinsics.areEqual(this.couponId, coupon.couponId) && Intrinsics.areEqual(this.countDown, coupon.countDown) && Intrinsics.areEqual(this.status, coupon.status);
    }

    public int hashCode() {
        Long l = this.couponId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.countDown;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.status;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Coupon(couponId=");
        sb.append(this.couponId);
        sb.append(", countDown=");
        sb.append(this.countDown);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getCountDown() {
        return this.countDown;
    }

    public final Long getCouponId() {
        return this.couponId;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public Coupon() {
        this(null, null, null);
    }

    public Coupon(Long l, Long l2, Integer num) {
        this.couponId = l;
        this.countDown = l2;
        this.status = num;
    }
}
