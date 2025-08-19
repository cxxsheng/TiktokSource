package com.bytedance.android.livesdk.livecommerce.network.response;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public final class ECFloatWindowDetail {

    @SerializedName("duration")
    public final Integer duration;

    @SerializedName("extraParams")
    public final ECFloatWindowDetailExtraParams extraParams;

    @SerializedName("isShow")
    public final Boolean isShow;

    @SerializedName("pendantImage")
    public final String pendantImage;

    @SerializedName("resource")
    public final String resource;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("uniqueID")
    public final String uniqueID;

    public final Integer LIZ() {
        return this.duration;
    }

    public final ECFloatWindowDetailExtraParams LIZIZ() {
        return this.extraParams;
    }

    public final String LIZJ() {
        return this.uniqueID;
    }
}
