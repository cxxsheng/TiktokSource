package com.ss.android.ugc.aweme.discover.tab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;

/* loaded from: classes20.dex */
public final class SearchCommodityTabResponse extends SearchApiResult {

    @SerializedName("data")
    public SearchCommodityTabList a;

    public final SearchCommodityTabList LJJLJLI() {
        return this.a;
    }
}
