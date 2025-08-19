package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class FastStartSchemaModel extends BaseSchemaModel {

    @SerializedName("source_params")
    public final String sourceParams;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_fast_live";
    }

    public final String getSourceParams() {
        return this.sourceParams;
    }

    public FastStartSchemaModel(String str) {
        this.sourceParams = str;
    }
}
