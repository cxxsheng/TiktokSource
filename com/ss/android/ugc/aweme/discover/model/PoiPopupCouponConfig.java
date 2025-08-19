package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes38.dex */
public final class PoiPopupCouponConfig implements Serializable {

    @SerializedName("coupon_data")
    public Map<String, ? extends Object> couponData;

    @SerializedName("schema")
    public String schema;

    public final Map<String, Object> getCouponData() {
        return this.couponData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setCouponData(Map<String, ? extends Object> map) {
        this.couponData = map;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
