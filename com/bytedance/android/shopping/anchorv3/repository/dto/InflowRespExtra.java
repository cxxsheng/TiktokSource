package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class InflowRespExtra implements Serializable {

    @SerializedName("ad_extra")
    public String adExtra;

    @SerializedName("logid")
    public String logId;

    public final String getAdExtra() {
        return this.adExtra;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final void setAdExtra(String str) {
        this.adExtra = str;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }
}
