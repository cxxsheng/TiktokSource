package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes37.dex */
public final class BasicTestSchemaModel extends BaseSchemaModel {

    @SerializedName("funcAction")
    public final String funcAction;

    @SerializedName("funcEnable")
    public final Boolean funcEnable;

    @SerializedName("funcParams")
    public final String funcParams;

    @SerializedName("funcType")
    public final String funcType;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_basic_test";
    }

    public final String getFuncAction() {
        return this.funcAction;
    }

    public final Boolean getFuncEnable() {
        return this.funcEnable;
    }

    public final String getFuncParams() {
        return this.funcParams;
    }

    public final String getFuncType() {
        return this.funcType;
    }

    public BasicTestSchemaModel(String str, Boolean bool, String str2, String str3) {
        this.funcType = str;
        this.funcEnable = bool;
        this.funcParams = str2;
        this.funcAction = str3;
    }
}
