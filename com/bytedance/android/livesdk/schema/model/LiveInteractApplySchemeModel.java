package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class LiveInteractApplySchemeModel extends BaseSchemaModel {

    @SerializedName("apply_source")
    public final String applySource;

    @SerializedName("apply_type")
    public final Integer applyType;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_interaction_apply";
    }

    public final String getApplySource() {
        return this.applySource;
    }

    public final Integer getApplyType() {
        return this.applyType;
    }
}
