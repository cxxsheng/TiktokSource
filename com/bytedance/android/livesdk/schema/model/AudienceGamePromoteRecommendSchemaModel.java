package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class AudienceGamePromoteRecommendSchemaModel extends BaseSchemaModel {

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("report_params")
    public final String reportParams;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_gamecp_audience_recommend";
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getReportParams() {
        return this.reportParams;
    }

    public AudienceGamePromoteRecommendSchemaModel(String str, String str2) {
        this.enterFrom = str;
        this.reportParams = str2;
    }
}
