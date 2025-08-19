package com.bytedance.android.shopping.sku.inner.repo.model;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.api.LogPbData;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class SkuYataAutoApplyCouponResponse extends CommerceBaseResponse {

    @SerializedName("coupon_ids")
    public final String couponIds;

    @SerializedName("log_pb")
    public final LogPbData logPbData;

    @SerializedName("toast")
    public final String toast;

    public final String getCouponIds() {
        return this.couponIds;
    }

    public final LogPbData getLogPbData() {
        return this.logPbData;
    }

    public final String getToast() {
        return this.toast;
    }
}
