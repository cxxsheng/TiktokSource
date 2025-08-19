package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class WordAssociateReportModel extends BaseSchemaModel {

    @SerializedName("request_page")
    public final String requestPage;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_report_room";
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public WordAssociateReportModel(String str) {
        this.requestPage = str;
    }
}
