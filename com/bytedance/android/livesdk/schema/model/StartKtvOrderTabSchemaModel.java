package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class StartKtvOrderTabSchemaModel extends BaseSchemaModel {

    @SerializedName("source_params")
    public String sourceParams;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_start_ktv_selected_order_tab";
    }

    public final String getSourceParams() {
        return this.sourceParams;
    }

    public final void setSourceParams(String str) {
        this.sourceParams = str;
    }
}
