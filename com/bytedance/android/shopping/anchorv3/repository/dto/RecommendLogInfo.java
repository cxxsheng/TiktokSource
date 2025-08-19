package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class RecommendLogInfo implements Serializable {

    @SerializedName("commodity_type")
    public final Integer commodityType;

    @SerializedName("recommend_info")
    public final String recommendInfo;

    @SerializedName("request_id")
    public final String requestId;

    public final Integer getCommodityType() {
        return this.commodityType;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final String getRequestId() {
        return this.requestId;
    }
}
