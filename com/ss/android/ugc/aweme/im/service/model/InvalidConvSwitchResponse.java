package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes31.dex */
public final class InvalidConvSwitchResponse extends BaseResponse {

    @SerializedName("status")
    public final int a;

    @SerializedName("schema")
    public final String b;

    public final String getSchema() {
        return this.b;
    }

    public final int getStatus() {
        return this.a;
    }
}
