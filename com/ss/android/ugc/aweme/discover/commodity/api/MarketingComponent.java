package com.ss.android.ugc.aweme.discover.commodity.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class MarketingComponent implements Serializable {

    @SerializedName("biz_params")
    public String bizParams = "";

    @SerializedName("biz_params_v2")
    public String bizParamsV2 = "";

    @SerializedName("url")
    public String url = "";

    @SerializedName("need_hide_pendant")
    public Boolean needHidePendant = Boolean.FALSE;

    public final String getBizParams() {
        return this.bizParams;
    }

    public final String getBizParamsV2() {
        return this.bizParamsV2;
    }

    public final Boolean getNeedHidePendant() {
        return this.needHidePendant;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setBizParams(String str) {
        this.bizParams = str;
    }

    public final void setBizParamsV2(String str) {
        this.bizParamsV2 = str;
    }

    public final void setNeedHidePendant(Boolean bool) {
        this.needHidePendant = bool;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
