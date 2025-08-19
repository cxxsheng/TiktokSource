package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class WithdrawSchemaModel extends BaseSchemaModel {

    @SerializedName("open_url")
    public final String openUrl;

    @SerializedName("tag")
    public final String tag;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_withdraw";
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getTag() {
        return this.tag;
    }

    public WithdrawSchemaModel(String str, String str2) {
        this.tag = str;
        this.openUrl = str2;
    }
}
