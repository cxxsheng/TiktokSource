package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class MultiLinkBroadcastOrSwtSceneSchemaModel extends BaseSchemaModel {

    @SerializedName("source_params")
    public final String sourceParams;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_switch_scene";
    }

    public final String getSourceParams() {
        return this.sourceParams;
    }

    public MultiLinkBroadcastOrSwtSceneSchemaModel(String str) {
        this.sourceParams = str;
    }
}
