package com.bytedance.locallife.model.poi.resp;

import com.bytedance.locallife.model.response.BaseResponse;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes45.dex */
public final class PoiCollectRecommendResponse extends BaseResponse implements Serializable {

    @SerializedName("has_more")
    public Integer hasMore;

    @SerializedName("similar_poi_list")
    public List<SimplePoiInfoStruct> recommendCollectList;

    public final Integer getHasMore() {
        return this.hasMore;
    }

    public final List<SimplePoiInfoStruct> getRecommendCollectList() {
        return this.recommendCollectList;
    }

    public final void setHasMore(Integer num) {
        this.hasMore = num;
    }

    public final void setRecommendCollectList(List<SimplePoiInfoStruct> list) {
        this.recommendCollectList = list;
    }
}
