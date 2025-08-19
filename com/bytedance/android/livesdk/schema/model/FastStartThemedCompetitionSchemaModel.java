package com.bytedance.android.livesdk.schema.model;

import X.C0BHG;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class FastStartThemedCompetitionSchemaModel extends BaseSchemaModel {
    public static final C0BHG Companion = new Object() { // from class: X.0BHG
    };

    @SerializedName("source_params")
    public final String sourceParams;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_start_themed_competition";
    }

    public final String getSourceParams() {
        return this.sourceParams;
    }
}
