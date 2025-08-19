package com.ss.android.ugc.aweme.search.smart.rerank.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class GeneralRerankAbModel implements Serializable {

    @SerializedName("enable_general_search_common_rerank")
    public int enableGeneralSearchCommonRerank;

    @SerializedName("enable_load_more_rerank")
    public int enableLoadMoreRerank;

    @SerializedName("enable_slide_end_rerank")
    public int enableSlideEndRerank;

    @SerializedName("is_dummy_rerank")
    public int isDummyRerank;

    @SerializedName("business_name")
    public String businessName = "general_search_common_rerank";

    @SerializedName("recent_impression_list_size")
    public int recentImpressionListSize = 10;

    public final String getBusinessName() {
        return this.businessName;
    }

    public final int getEnableGeneralSearchCommonRerank() {
        return this.enableGeneralSearchCommonRerank;
    }

    public final int getEnableLoadMoreRerank() {
        return this.enableLoadMoreRerank;
    }

    public final int getEnableSlideEndRerank() {
        return this.enableSlideEndRerank;
    }

    public final int getRecentImpressionListSize() {
        return this.recentImpressionListSize;
    }

    public final int isDummyRerank() {
        return this.isDummyRerank;
    }

    public final void setBusinessName(String str) {
        this.businessName = str;
    }

    public final void setDummyRerank(int i) {
        this.isDummyRerank = i;
    }

    public final void setEnableGeneralSearchCommonRerank(int i) {
        this.enableGeneralSearchCommonRerank = i;
    }

    public final void setEnableLoadMoreRerank(int i) {
        this.enableLoadMoreRerank = i;
    }

    public final void setEnableSlideEndRerank(int i) {
        this.enableSlideEndRerank = i;
    }

    public final void setRecentImpressionListSize(int i) {
        this.recentImpressionListSize = i;
    }
}
