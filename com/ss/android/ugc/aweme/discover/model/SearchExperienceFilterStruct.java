package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchExperienceFilterStruct implements Serializable {

    @SerializedName("filter_bar")
    public SearchExperienceFilterBarStruct filterBar;

    public final SearchExperienceFilterBarStruct getFilterBar() {
        return this.filterBar;
    }

    public final void setFilterBar(SearchExperienceFilterBarStruct searchExperienceFilterBarStruct) {
        this.filterBar = searchExperienceFilterBarStruct;
    }
}
