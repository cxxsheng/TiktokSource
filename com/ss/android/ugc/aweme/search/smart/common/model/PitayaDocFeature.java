package com.ss.android.ugc.aweme.search.smart.common.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class PitayaDocFeature implements Serializable {

    @SerializedName("data")
    public String data;

    @SerializedName("search_result_id")
    public String searchResultId;

    public final String getData() {
        return this.data;
    }

    public final String getSearchResultId() {
        return this.searchResultId;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setSearchResultId(String str) {
        this.searchResultId = str;
    }
}
