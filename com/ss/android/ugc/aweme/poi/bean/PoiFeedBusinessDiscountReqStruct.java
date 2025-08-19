package com.ss.android.ugc.aweme.poi.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class PoiFeedBusinessDiscountReqStruct implements Serializable {

    @SerializedName("aweme_id")
    public final String awemeId;

    @SerializedName("business_id")
    public final String businessId;

    @SerializedName("business_poi_id")
    public final String businessPoiId;

    @SerializedName("total_vv")
    public final Long totalVV;

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final String getBusinessPoiId() {
        return this.businessPoiId;
    }

    public final Long getTotalVV() {
        return this.totalVV;
    }

    public PoiFeedBusinessDiscountReqStruct() {
        this("", "", "", 0L);
    }

    public PoiFeedBusinessDiscountReqStruct(String str, String str2, String str3, Long l) {
        this.awemeId = str;
        this.businessId = str2;
        this.businessPoiId = str3;
        this.totalVV = l;
    }
}
