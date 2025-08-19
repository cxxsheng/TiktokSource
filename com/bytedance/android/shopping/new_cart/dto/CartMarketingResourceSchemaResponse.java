package com.bytedance.android.shopping.new_cart.dto;

import X.C359970DxA;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class CartMarketingResourceSchemaResponse implements Serializable {
    public static final C359970DxA Companion = new Object() { // from class: X.0DxA
    };
    public static final long serialVersionUID = 1;

    @SerializedName("coupon_schema")
    public final String couponSchema;

    @SerializedName("is_show")
    public final boolean isShow;

    public final String getCouponSchema() {
        return this.couponSchema;
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public CartMarketingResourceSchemaResponse() {
        this(false, null);
    }

    public CartMarketingResourceSchemaResponse(boolean z, String str) {
        this.isShow = z;
        this.couponSchema = str;
    }
}
