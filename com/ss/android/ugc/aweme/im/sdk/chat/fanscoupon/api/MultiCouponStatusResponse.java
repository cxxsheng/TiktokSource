package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MultiCouponStatusResponse extends BaseResponse implements Serializable {

    @SerializedName("coupon_status_infos")
    public CouponStatusInfo[] couponStatusList;

    public final MultiCouponStatusResponse copy(CouponStatusInfo[] couponStatusInfoArr) {
        return new MultiCouponStatusResponse(couponStatusInfoArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MultiCouponStatusResponse) && Intrinsics.areEqual(this.couponStatusList, ((MultiCouponStatusResponse) obj).couponStatusList);
    }

    public int hashCode() {
        CouponStatusInfo[] couponStatusInfoArr = this.couponStatusList;
        if (couponStatusInfoArr == null) {
            return 0;
        }
        return Arrays.hashCode(couponStatusInfoArr);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiCouponStatusResponse(couponStatusList=");
        sb.append(Arrays.toString(this.couponStatusList));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CouponStatusInfo[] getCouponStatusList() {
        return this.couponStatusList;
    }

    public MultiCouponStatusResponse() {
        this(null);
    }

    public final void setCouponStatusList(CouponStatusInfo[] couponStatusInfoArr) {
        this.couponStatusList = couponStatusInfoArr;
    }

    public MultiCouponStatusResponse(CouponStatusInfo[] couponStatusInfoArr) {
        this.couponStatusList = couponStatusInfoArr;
    }
}
