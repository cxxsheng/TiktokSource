package com.ss.android.ugc.aweme.search.smart.rerank.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class GeneralPrerenderAbModel implements Serializable {

    @SerializedName("enable_general_search_prerender")
    public int enableGeneralSearchPrerender;

    @SerializedName("enable_loadmore_prerender")
    public int enableLoadMorePrerender;

    @SerializedName("enable_refresh_prerender")
    public int enableRefreshPrerender;

    @SerializedName("enable_slide_end_prerender")
    public int enableSlideEndPrerender;

    @SerializedName("is_dummy_prerender")
    public int isDummyPrerender;

    @SerializedName("prerender_interval_time")
    public final int prerenderIntervalDuration;

    @SerializedName("business_name")
    public String businessName = "general_search_prerender";

    @SerializedName("up_list_size")
    public int upListSize = 10;

    @SerializedName("down_list_size")
    public int downListSize = 10;

    @SerializedName("lag_size")
    public int lagSize = 10;

    public final String getBusinessName() {
        return this.businessName;
    }

    public final int getDownListSize() {
        return this.downListSize;
    }

    public final int getEnableGeneralSearchPrerender() {
        return this.enableGeneralSearchPrerender;
    }

    public final int getEnableLoadMorePrerender() {
        return this.enableLoadMorePrerender;
    }

    public final int getEnableRefreshPrerender() {
        return this.enableRefreshPrerender;
    }

    public final int getEnableSlideEndPrerender() {
        return this.enableSlideEndPrerender;
    }

    public final int getLagSize() {
        return this.lagSize;
    }

    public final int getPrerenderIntervalDuration() {
        return this.prerenderIntervalDuration;
    }

    public final int getUpListSize() {
        return this.upListSize;
    }

    public final int isDummyPrerender() {
        return this.isDummyPrerender;
    }

    public final void setBusinessName(String str) {
        this.businessName = str;
    }

    public final void setDownListSize(int i) {
        this.downListSize = i;
    }

    public final void setDummyPrerender(int i) {
        this.isDummyPrerender = i;
    }

    public final void setEnableGeneralSearchPrerender(int i) {
        this.enableGeneralSearchPrerender = i;
    }

    public final void setEnableLoadMorePrerender(int i) {
        this.enableLoadMorePrerender = i;
    }

    public final void setEnableRefreshPrerender(int i) {
        this.enableRefreshPrerender = i;
    }

    public final void setEnableSlideEndPrerender(int i) {
        this.enableSlideEndPrerender = i;
    }

    public final void setLagSize(int i) {
        this.lagSize = i;
    }

    public final void setUpListSize(int i) {
        this.upListSize = i;
    }
}
