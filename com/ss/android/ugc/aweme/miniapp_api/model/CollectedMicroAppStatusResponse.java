package com.ss.android.ugc.aweme.miniapp_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes2.dex */
public final class CollectedMicroAppStatusResponse extends BaseResponse {

    @SerializedName("micro_app_info")
    public MicroAppInfo microAppInfo;

    public final MicroAppInfo getMicroAppInfo() {
        return this.microAppInfo;
    }

    public final void setMicroAppInfo(MicroAppInfo microAppInfo) {
        this.microAppInfo = microAppInfo;
    }
}
