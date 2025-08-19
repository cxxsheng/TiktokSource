package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECApplyCouponResponse extends ECApiData implements Serializable {

    @SerializedName("coupon_ids")
    public String couponId;

    public final ECApplyCouponResponse copy(String str) {
        return new ECApplyCouponResponse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECApplyCouponResponse) && Intrinsics.areEqual(this.couponId, ((ECApplyCouponResponse) obj).couponId);
    }

    public int hashCode() {
        String str = this.couponId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECApplyCouponResponse(couponId=");
        sb.append(this.couponId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCouponId() {
        return this.couponId;
    }

    public ECApplyCouponResponse() {
        this(null);
    }

    public final void setCouponId(String str) {
        this.couponId = str;
    }

    public ECApplyCouponResponse(String str) {
        this.couponId = str;
    }
}
