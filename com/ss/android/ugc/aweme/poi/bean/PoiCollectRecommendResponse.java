package com.ss.android.ugc.aweme.poi.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes45.dex */
public final class PoiCollectRecommendResponse extends BaseResponse implements Serializable {

    @SerializedName("has_more")
    public final Integer hasMore;

    @SerializedName("similar_poi_list")
    public final List<SimplePoiInfoStruct> recommendCollectList;

    public final Integer getHasMore() {
        return this.hasMore;
    }

    public final List<SimplePoiInfoStruct> getRecommendCollectList() {
        return this.recommendCollectList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiCollectRecommendResponse(Integer num, List<? extends SimplePoiInfoStruct> list) {
        this.hasMore = num;
        this.recommendCollectList = list;
    }
}
