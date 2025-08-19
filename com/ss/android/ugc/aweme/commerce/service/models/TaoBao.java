package com.ss.android.ugc.aweme.commerce.service.models;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TaoBao implements Serializable {

    @SerializedName("coupon")
    public TaobaoCouponInfo coupon;

    public final TaoBao copy(TaobaoCouponInfo taobaoCouponInfo) {
        return new TaoBao(taobaoCouponInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TaoBao) && Intrinsics.areEqual(this.coupon, ((TaoBao) obj).coupon);
    }

    public int hashCode() {
        TaobaoCouponInfo taobaoCouponInfo = this.coupon;
        if (taobaoCouponInfo == null) {
            return 0;
        }
        return taobaoCouponInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaoBao(coupon=");
        sb.append(this.coupon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TaobaoCouponInfo getCoupon() {
        return this.coupon;
    }

    public final void setCoupon(TaobaoCouponInfo taobaoCouponInfo) {
        this.coupon = taobaoCouponInfo;
    }

    public TaoBao(TaobaoCouponInfo taobaoCouponInfo) {
        this.coupon = taobaoCouponInfo;
    }
}
