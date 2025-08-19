package com.ss.android.ugc.aweme.xsearch.commoditylist;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class ILynxSearchCommodityList$ScrollAnchorInfo implements Serializable {

    @SerializedName("index")
    public Integer index;

    public final Integer getIndex() {
        return this.index;
    }

    public ILynxSearchCommodityList$ScrollAnchorInfo() {
        this(null);
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public ILynxSearchCommodityList$ScrollAnchorInfo(Integer num) {
        this.index = num;
    }
}
