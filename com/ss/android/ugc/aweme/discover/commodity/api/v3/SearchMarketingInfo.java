package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SurpriseInsertCouponConfig;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes15.dex */
public final class SearchMarketingInfo implements Serializable {

    @SerializedName("coupon_pitaya_data")
    public Map<String, String> couponPitayaData;

    @SerializedName("insert_coupon_config")
    public SurpriseInsertCouponConfig insertCouponConfig;

    @SerializedName("pendant_toast")
    public String pendantToast;

    public final Map<String, String> getCouponPitayaData() {
        return this.couponPitayaData;
    }

    public final SurpriseInsertCouponConfig getInsertCouponConfig() {
        return this.insertCouponConfig;
    }

    public final String getPendantToast() {
        return this.pendantToast;
    }

    public final void setCouponPitayaData(Map<String, String> map) {
        this.couponPitayaData = map;
    }

    public final void setInsertCouponConfig(SurpriseInsertCouponConfig surpriseInsertCouponConfig) {
        this.insertCouponConfig = surpriseInsertCouponConfig;
    }

    public final void setPendantToast(String str) {
        this.pendantToast = str;
    }
}
