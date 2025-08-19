package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiHighLightVideo implements Serializable {

    @SerializedName("highlight_video")
    public final List<Object> awemeList;

    @SerializedName("lynx_data")
    public final PoiLynxStruct lynxStruct;

    @SerializedName("poi_recommend_info")
    public final PoiRecommendInfo poi_recommend_info;

    @SerializedName("highlight_video_reviews")
    public final List<Object> reviews;

    public final PoiHighLightVideo copy(List<Object> list, PoiRecommendInfo poiRecommendInfo, List<Object> list2, PoiLynxStruct poiLynxStruct) {
        return new PoiHighLightVideo(list, poiRecommendInfo, list2, poiLynxStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiHighLightVideo)) {
            return false;
        }
        PoiHighLightVideo poiHighLightVideo = (PoiHighLightVideo) obj;
        return Intrinsics.areEqual(this.awemeList, poiHighLightVideo.awemeList) && Intrinsics.areEqual(this.poi_recommend_info, poiHighLightVideo.poi_recommend_info) && Intrinsics.areEqual(this.reviews, poiHighLightVideo.reviews) && Intrinsics.areEqual(this.lynxStruct, poiHighLightVideo.lynxStruct);
    }

    public int hashCode() {
        List<Object> list = this.awemeList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        PoiRecommendInfo poiRecommendInfo = this.poi_recommend_info;
        int iHashCode2 = (iHashCode + (poiRecommendInfo == null ? 0 : poiRecommendInfo.hashCode())) * 31;
        List<Object> list2 = this.reviews;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        PoiLynxStruct poiLynxStruct = this.lynxStruct;
        return iHashCode3 + (poiLynxStruct != null ? poiLynxStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiHighLightVideo(awemeList=");
        sb.append(this.awemeList);
        sb.append(", poi_recommend_info=");
        sb.append(this.poi_recommend_info);
        sb.append(", reviews=");
        sb.append(this.reviews);
        sb.append(", lynxStruct=");
        sb.append(this.lynxStruct);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> getAwemeList() {
        return this.awemeList;
    }

    public final PoiLynxStruct getLynxStruct() {
        return this.lynxStruct;
    }

    public final PoiRecommendInfo getPoi_recommend_info() {
        return this.poi_recommend_info;
    }

    public final List<Object> getReviews() {
        return this.reviews;
    }

    public PoiHighLightVideo() {
        this(null, null, null, null);
    }

    public PoiHighLightVideo(List<Object> list, PoiRecommendInfo poiRecommendInfo, List<Object> list2, PoiLynxStruct poiLynxStruct) {
        this.awemeList = list;
        this.poi_recommend_info = poiRecommendInfo;
        this.reviews = list2;
        this.lynxStruct = poiLynxStruct;
    }
}
