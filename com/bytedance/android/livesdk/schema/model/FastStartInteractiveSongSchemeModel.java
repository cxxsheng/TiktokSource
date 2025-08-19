package com.bytedance.android.livesdk.schema.model;

import X.C0BHD;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class FastStartInteractiveSongSchemeModel extends BaseSchemaModel {
    public static final C0BHD Companion = new Object() { // from class: X.0BHD
    };

    @SerializedName("source_params")
    public final String sourceParams;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_start_multi_order_sing";
    }

    public final String getSourceParams() {
        return this.sourceParams;
    }
}
