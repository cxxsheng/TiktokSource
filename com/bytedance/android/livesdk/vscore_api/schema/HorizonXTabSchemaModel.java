package com.bytedance.android.livesdk.vscore_api.schema;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class HorizonXTabSchemaModel extends BaseSchemaModel {

    @SerializedName("tab_id")
    public final Integer tabId = 0;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_horizon_xtab";
    }

    public final Integer getTabId() {
        return this.tabId;
    }
}
