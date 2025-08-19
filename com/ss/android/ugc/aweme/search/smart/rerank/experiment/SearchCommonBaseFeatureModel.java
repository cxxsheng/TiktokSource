package com.ss.android.ugc.aweme.search.smart.rerank.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchCommonBaseFeatureModel implements Serializable {

    @SerializedName("enable_search_common_base_feature")
    public int enableSearchCommonBaseFeature;

    @SerializedName("business_name")
    public String businessName = "search_pitaya_common_feature";

    @SerializedName("interval_duration")
    public long intervalDuration = 1000;

    public final String getBusinessName() {
        return this.businessName;
    }

    public final int getEnableSearchCommonBaseFeature() {
        return this.enableSearchCommonBaseFeature;
    }

    public final long getIntervalDuration() {
        return this.intervalDuration;
    }

    public final void setBusinessName(String str) {
        this.businessName = str;
    }

    public final void setEnableSearchCommonBaseFeature(int i) {
        this.enableSearchCommonBaseFeature = i;
    }

    public final void setIntervalDuration(long j) {
        this.intervalDuration = j;
    }
}
