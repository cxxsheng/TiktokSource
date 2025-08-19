package com.ss.android.ugc.aweme.im.sdk.resource;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes17.dex */
public final class DynamicFeaturePanelResponse implements Serializable {

    @SerializedName("dynamic_results")
    public Map<String, DynamicStrategyPanelResult> dynamicResult;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final Map<String, DynamicStrategyPanelResult> getDynamicResult() {
        return this.dynamicResult;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setDynamicResult(Map<String, DynamicStrategyPanelResult> map) {
        this.dynamicResult = map;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
