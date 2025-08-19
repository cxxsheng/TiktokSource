package com.bytedance.android.livesdk.livecommerce.network.response;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public final class ECFloatWindowDetailExtraParams {

    @SerializedName("coin")
    public final String coin = "0";

    @SerializedName("schema")
    public final String schema;

    @SerializedName("taskFinishMsg")
    public final String taskFinishMsg;

    public final String LIZ() {
        return this.taskFinishMsg;
    }
}
