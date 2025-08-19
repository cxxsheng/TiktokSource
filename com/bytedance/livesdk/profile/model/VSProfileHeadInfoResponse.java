package com.bytedance.livesdk.profile.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class VSProfileHeadInfoResponse {

    @SerializedName("data")
    public VSProfileHeadInfoData data;

    public final VSProfileHeadInfoData getData() {
        return this.data;
    }

    public final void setData(VSProfileHeadInfoData vSProfileHeadInfoData) {
        this.data = vSProfileHeadInfoData;
    }
}
