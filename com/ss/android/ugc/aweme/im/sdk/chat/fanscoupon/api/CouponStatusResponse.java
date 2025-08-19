package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CouponStatusResponse extends BaseResponse implements Serializable {

    @SerializedName("apply_status")
    public Integer applyStatus;

    @SerializedName("coupon_status_info")
    public CouponStatusInfo couponStatus;

    @SerializedName("toast")
    public String toast;

    public final CouponStatusResponse copy(CouponStatusInfo couponStatusInfo, Integer num, String str) {
        return new CouponStatusResponse(couponStatusInfo, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponStatusResponse)) {
            return false;
        }
        CouponStatusResponse couponStatusResponse = (CouponStatusResponse) obj;
        return Intrinsics.areEqual(this.couponStatus, couponStatusResponse.couponStatus) && Intrinsics.areEqual(this.applyStatus, couponStatusResponse.applyStatus) && Intrinsics.areEqual(this.toast, couponStatusResponse.toast);
    }

    public int hashCode() {
        CouponStatusInfo couponStatusInfo = this.couponStatus;
        int iHashCode = (couponStatusInfo == null ? 0 : couponStatusInfo.hashCode()) * 31;
        Integer num = this.applyStatus;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.toast;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponStatusResponse(couponStatus=");
        sb.append(this.couponStatus);
        sb.append(", applyStatus=");
        sb.append(this.applyStatus);
        sb.append(", toast=");
        sb.append(this.toast);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getApplyStatus() {
        return this.applyStatus;
    }

    public final CouponStatusInfo getCouponStatus() {
        return this.couponStatus;
    }

    public final String getToast() {
        return this.toast;
    }

    public CouponStatusResponse() {
        this(null, null, "");
    }

    public final void setApplyStatus(Integer num) {
        this.applyStatus = num;
    }

    public final void setCouponStatus(CouponStatusInfo couponStatusInfo) {
        this.couponStatus = couponStatusInfo;
    }

    public final void setToast(String str) {
        this.toast = str;
    }

    public CouponStatusResponse(CouponStatusInfo couponStatusInfo, Integer num, String str) {
        this.couponStatus = couponStatusInfo;
        this.applyStatus = num;
        this.toast = str;
    }
}
