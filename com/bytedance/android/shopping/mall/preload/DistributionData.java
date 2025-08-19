package com.bytedance.android.shopping.mall.preload;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public final class DistributionData {

    @SerializedName("redirect_url")
    public String redirectUrl;

    @SerializedName("url_type")
    public Integer urlType;

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final Integer getUrlType() {
        return this.urlType;
    }

    public final void setRedirectUrl(String str) {
        this.redirectUrl = str;
    }

    public final void setUrlType(Integer num) {
        this.urlType = num;
    }
}
