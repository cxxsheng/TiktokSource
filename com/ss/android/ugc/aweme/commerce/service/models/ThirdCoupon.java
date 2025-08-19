package com.ss.android.ugc.aweme.commerce.service.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes34.dex */
public final class ThirdCoupon implements Serializable {

    @SerializedName("coupon")
    public List<Object> coupons;

    public final List<Object> getCoupons() {
        return this.coupons;
    }

    public final void setCoupons(List<Object> list) {
        this.coupons = list;
    }
}
