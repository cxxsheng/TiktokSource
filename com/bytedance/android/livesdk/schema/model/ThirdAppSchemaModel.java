package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class ThirdAppSchemaModel extends BaseSchemaModel {

    @SerializedName("act_name")
    public final String actName;

    @SerializedName("pkg_name")
    public final String pkgName;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_open_third_app";
    }

    public final String getActName() {
        return this.actName;
    }

    public final String getPkgName() {
        return this.pkgName;
    }

    public ThirdAppSchemaModel(String str, String str2) {
        this.pkgName = str;
        this.actName = str2;
    }
}
