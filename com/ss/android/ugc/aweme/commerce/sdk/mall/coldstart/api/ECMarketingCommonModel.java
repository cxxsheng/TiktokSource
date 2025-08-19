package com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes48.dex */
public class ECMarketingCommonModel implements Serializable {

    @SerializedName("cache_strategy")
    public final Integer cacheStrategy;

    @SerializedName("resource_type")
    public final String resourceType;

    @SerializedName("urls")
    public List<String> urls;

    public final Integer getCacheStrategy() {
        return this.cacheStrategy;
    }

    public final String getResourceType() {
        return this.resourceType;
    }

    public final List<String> getUrls() {
        return this.urls;
    }

    public final void setUrls(List<String> list) {
        this.urls = list;
    }
}
