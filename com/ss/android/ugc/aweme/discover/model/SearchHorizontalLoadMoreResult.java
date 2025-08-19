package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes20.dex */
public final class SearchHorizontalLoadMoreResult {

    @SerializedName("raw_data_diff")
    public String rawDataDiff;

    @SerializedName("status_code")
    public Integer statusCode = -1;

    @SerializedName("aweme_list")
    public List<Aweme> awemeList = new ArrayList();

    public final List<Aweme> LIZ() {
        return this.awemeList;
    }

    public final String LIZIZ() {
        return this.rawDataDiff;
    }

    public final Integer LIZJ() {
        return this.statusCode;
    }
}
