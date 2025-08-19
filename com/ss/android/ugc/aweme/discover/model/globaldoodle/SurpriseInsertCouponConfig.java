package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SurpriseInsertCouponConfig implements Serializable {

    @SerializedName("explore_goods_count")
    public Integer exploreGoodsCount;

    public final Integer getExploreGoodsCount() {
        return this.exploreGoodsCount;
    }

    public final void setExploreGoodsCount(Integer num) {
        this.exploreGoodsCount = num;
    }
}
