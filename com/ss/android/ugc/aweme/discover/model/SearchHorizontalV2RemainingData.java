package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class SearchHorizontalV2RemainingData {

    @SerializedName("dynamic_patch")
    public SearchLoadMoreV2DynamicPatch dynamicPatch;

    public final SearchLoadMoreV2DynamicPatch LIZ() {
        return this.dynamicPatch;
    }

    public final void LIZIZ(SearchLoadMoreV2DynamicPatch searchLoadMoreV2DynamicPatch) {
        this.dynamicPatch = searchLoadMoreV2DynamicPatch;
    }
}
