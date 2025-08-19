package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchGrouponSmartPredictConfig implements Serializable {

    @SerializedName("business_name")
    public String businessName = "groupon_tab_search_predict";

    @SerializedName("enable")
    public Boolean enable;

    @SerializedName("enable_guess_prefetch")
    public Boolean enableGuessPrefetch;

    @SerializedName("enable_result_prefetch")
    public Boolean enableResultPrefetch;

    public final String getBusinessName() {
        return this.businessName;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Boolean getEnableGuessPrefetch() {
        return this.enableGuessPrefetch;
    }

    public final Boolean getEnableResultPrefetch() {
        return this.enableResultPrefetch;
    }

    public SearchGrouponSmartPredictConfig() {
        Boolean bool = Boolean.FALSE;
        this.enable = bool;
        this.enableGuessPrefetch = bool;
        this.enableResultPrefetch = bool;
    }

    public final void setBusinessName(String str) {
        this.businessName = str;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setEnableGuessPrefetch(Boolean bool) {
        this.enableGuessPrefetch = bool;
    }

    public final void setEnableResultPrefetch(Boolean bool) {
        this.enableResultPrefetch = bool;
    }
}
