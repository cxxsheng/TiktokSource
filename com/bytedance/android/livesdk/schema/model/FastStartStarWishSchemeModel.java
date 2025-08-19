package com.bytedance.android.livesdk.schema.model;

import X.C0BH9;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class FastStartStarWishSchemeModel extends BaseSchemaModel {
    public static final C0BH9 Companion = new Object() { // from class: X.0BH9
    };

    @SerializedName("source_params")
    public final String sourceParams;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_open_star_wish";
    }

    public final String getSourceParams() {
        return this.sourceParams;
    }
}
