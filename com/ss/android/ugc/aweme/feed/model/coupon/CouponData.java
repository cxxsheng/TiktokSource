package com.ss.android.ugc.aweme.feed.model.coupon;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CouponData implements Serializable {

    @SerializedName("applied")
    public final boolean applied;

    @SerializedName("coupon")
    public final Coupon coupon;

    @SerializedName("coupon_meta")
    public final CouponMeta couponMeta;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final CouponExtra extra;

    public final CouponData copy(Coupon coupon, CouponMeta couponMeta, boolean z, CouponExtra couponExtra) {
        return new CouponData(coupon, couponMeta, z, couponExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponData)) {
            return false;
        }
        CouponData couponData = (CouponData) obj;
        return Intrinsics.areEqual(this.coupon, couponData.coupon) && Intrinsics.areEqual(this.couponMeta, couponData.couponMeta) && this.applied == couponData.applied && Intrinsics.areEqual(this.extra, couponData.extra);
    }

    public int hashCode() {
        Coupon coupon = this.coupon;
        int iHashCode = (coupon == null ? 0 : coupon.hashCode()) * 31;
        CouponMeta couponMeta = this.couponMeta;
        int iHashCode2 = (((iHashCode + (couponMeta == null ? 0 : couponMeta.hashCode())) * 31) + (this.applied ? 1231 : 1237)) * 31;
        CouponExtra couponExtra = this.extra;
        return iHashCode2 + (couponExtra != null ? couponExtra.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponData(coupon=");
        sb.append(this.coupon);
        sb.append(", couponMeta=");
        sb.append(this.couponMeta);
        sb.append(", applied=");
        sb.append(this.applied);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getApplied() {
        return this.applied;
    }

    public final Coupon getCoupon() {
        return this.coupon;
    }

    public final CouponMeta getCouponMeta() {
        return this.couponMeta;
    }

    public final CouponExtra getExtra() {
        return this.extra;
    }

    public CouponData() {
        this(null, null, false, null);
    }

    public CouponData(Coupon coupon, CouponMeta couponMeta, boolean z, CouponExtra couponExtra) {
        this.coupon = coupon;
        this.couponMeta = couponMeta;
        this.applied = z;
        this.extra = couponExtra;
    }
}
