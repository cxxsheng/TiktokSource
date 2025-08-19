package com.ss.android.ugc.aweme.plugin.xground.player.depend.model;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes17.dex */
public final class BaseCloudGameResponse extends BaseResponse {

    @SerializedName("code")
    public int code = -1;

    @SerializedName("data")
    public JsonObject data;

    public final int getCode() {
        return this.code;
    }

    public final JsonObject getData() {
        return this.data;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(JsonObject jsonObject) {
        this.data = jsonObject;
    }
}
