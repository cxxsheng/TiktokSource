package com.bytedance.android.shopping.inflow.common.data.api;

import X.C343110DQk;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class ApplyCouponResponse extends CommerceBaseResponse {

    @SerializedName("coupon")
    public final C343110DQk coupon;

    public final C343110DQk getCoupon() {
        return this.coupon;
    }
}
