package com.ss.android.ugc.aweme.miniapp_api.model.profile;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes36.dex */
public final class MiniAppOrderListResponse extends BaseResponse {

    @SerializedName("micro_app_orders")
    public final List<MiniAppOrderInfo> microAppOrders;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("total_num")
    public final int totalNum;

    public final List<MiniAppOrderInfo> getMicroAppOrders() {
        return this.microAppOrders;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getTotalNum() {
        return this.totalNum;
    }
}
