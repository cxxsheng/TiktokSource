package com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class HybridRespExtra implements Serializable {

    @SerializedName("enter_time")
    public final String enterTime;

    @SerializedName("request_id")
    public final String requestId;

    public final String getEnterTime() {
        return this.enterTime;
    }

    public final String getRequestId() {
        return this.requestId;
    }
}
