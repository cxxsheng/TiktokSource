package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class CategorySchemaModel extends BaseSchemaModel {

    @SerializedName("category")
    public final String category;

    @SerializedName("type")
    public final String type;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_category";
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getType() {
        return this.type;
    }

    public CategorySchemaModel(String str, String str2) {
        this.type = str;
        this.category = str2;
    }
}
