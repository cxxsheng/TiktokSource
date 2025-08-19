package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class LiveAdSchemaModel extends BaseSchemaModel {

    @SerializedName("url")
    public final String url;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_ad_popup";
    }

    public final String getUrl() {
        return this.url;
    }

    public LiveAdSchemaModel(String str) {
        this.url = str;
    }
}
