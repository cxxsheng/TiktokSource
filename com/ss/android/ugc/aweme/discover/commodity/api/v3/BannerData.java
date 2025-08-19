package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class BannerData implements Serializable {

    @SerializedName("original_product_card")
    public SearchAggregateCommodity originCommodity;

    public final SearchAggregateCommodity getOriginCommodity() {
        return this.originCommodity;
    }

    public final void setOriginCommodity(SearchAggregateCommodity searchAggregateCommodity) {
        this.originCommodity = searchAggregateCommodity;
    }
}
