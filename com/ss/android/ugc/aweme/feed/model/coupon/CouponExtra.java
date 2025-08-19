package com.ss.android.ugc.aweme.feed.model.coupon;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CouponExtra implements Serializable {

    @SerializedName("exchange_amount")
    public final Long exchangeAmount;

    @SerializedName("exchange_type")
    public final String exchangeType;

    public final CouponExtra copy(String str, Long l) {
        return new CouponExtra(str, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponExtra)) {
            return false;
        }
        CouponExtra couponExtra = (CouponExtra) obj;
        return Intrinsics.areEqual(this.exchangeType, couponExtra.exchangeType) && Intrinsics.areEqual(this.exchangeAmount, couponExtra.exchangeAmount);
    }

    public int hashCode() {
        String str = this.exchangeType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.exchangeAmount;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponExtra(exchangeType=");
        sb.append(this.exchangeType);
        sb.append(", exchangeAmount=");
        sb.append(this.exchangeAmount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getExchangeAmount() {
        return this.exchangeAmount;
    }

    public final String getExchangeType() {
        return this.exchangeType;
    }

    public CouponExtra() {
        this(null, null);
    }

    public CouponExtra(String str, Long l) {
        this.exchangeType = str;
        this.exchangeAmount = l;
    }
}
