package com.bytedance.android.livesdk.schema.model;

import X.C0BHB;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class FastStartSelfDisciplineSchemeModel extends BaseSchemaModel {
    public static final C0BHB Companion = new Object() { // from class: X.0BHB
    };

    @SerializedName("source_params")
    public final String sourceParams;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_start_self_discipline";
    }

    public final String getSourceParams() {
        return this.sourceParams;
    }
}
