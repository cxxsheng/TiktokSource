package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class MultiLinkOpenPanelSchemaModel extends BaseSchemaModel {

    @SerializedName("sub_type")
    public final Integer subType;

    @SerializedName("type")
    public final Integer type;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_open_multi_link_panel";
    }

    public final Integer getSubType() {
        return this.subType;
    }

    public final Integer getType() {
        return this.type;
    }

    public MultiLinkOpenPanelSchemaModel(Integer num, Integer num2) {
        this.type = num;
        this.subType = num2;
    }
}
