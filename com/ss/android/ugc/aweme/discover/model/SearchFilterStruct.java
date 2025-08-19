package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchFilterStruct implements Serializable {

    @SerializedName("filter_bar")
    public SearchFilterBarStruct filterBar;

    public final SearchFilterBarStruct getFilterBar() {
        return this.filterBar;
    }

    public final void setFilterBar(SearchFilterBarStruct searchFilterBarStruct) {
        this.filterBar = searchFilterBarStruct;
    }
}
