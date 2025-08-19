package com.bytedance.locallife.poi.view.mall.model;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MallPoiCell implements Serializable {

    @SerializedName("distance_val")
    public final String distanceM;
    public boolean hasMobShow;

    @SerializedName("highlight_video_reviews")
    public final List<HighlightVideoReviews> highReviews;

    @SerializedName("poi_info")
    public final MallPoiInfo poiInfo;

    @SerializedName("poi_label")
    public final String poiLabel;

    @SerializedName("recommend_percent_tag")
    public String recommendPercentTag;

    @SerializedName("sort_req_id")
    public final String reqId;

    @SerializedName("poi_label_show")
    public final Integer showLabel;

    @SerializedName("sort_id")
    public final String sortId;

    @SerializedName("sort_session_id")
    public final String sortSessionId;

    @SerializedName("spu_infos")
    public final List<CommonSpuInfo> spuInfo;

    @SerializedName("need_br")
    public final Boolean tabId;

    public final MallPoiCell copy(List<HighlightVideoReviews> list, Boolean bool, MallPoiInfo mallPoiInfo, String str, String str2, List<CommonSpuInfo> list2, String str3, String str4, String str5, String str6, Integer num, boolean z) {
        return new MallPoiCell(list, bool, mallPoiInfo, str, str2, list2, str3, str4, str5, str6, num, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallPoiCell)) {
            return false;
        }
        MallPoiCell mallPoiCell = (MallPoiCell) obj;
        return Intrinsics.areEqual(this.highReviews, mallPoiCell.highReviews) && Intrinsics.areEqual(this.tabId, mallPoiCell.tabId) && Intrinsics.areEqual(this.poiInfo, mallPoiCell.poiInfo) && Intrinsics.areEqual(this.recommendPercentTag, mallPoiCell.recommendPercentTag) && Intrinsics.areEqual(this.poiLabel, mallPoiCell.poiLabel) && Intrinsics.areEqual(this.spuInfo, mallPoiCell.spuInfo) && Intrinsics.areEqual(this.sortId, mallPoiCell.sortId) && Intrinsics.areEqual(this.reqId, mallPoiCell.reqId) && Intrinsics.areEqual(this.sortSessionId, mallPoiCell.sortSessionId) && Intrinsics.areEqual(this.distanceM, mallPoiCell.distanceM) && Intrinsics.areEqual(this.showLabel, mallPoiCell.showLabel) && this.hasMobShow == mallPoiCell.hasMobShow;
    }

    public int hashCode() {
        List<HighlightVideoReviews> list = this.highReviews;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.tabId;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        MallPoiInfo mallPoiInfo = this.poiInfo;
        int iHashCode3 = (iHashCode2 + (mallPoiInfo == null ? 0 : mallPoiInfo.hashCode())) * 31;
        String str = this.recommendPercentTag;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.poiLabel;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<CommonSpuInfo> list2 = this.spuInfo;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.sortId;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.reqId;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sortSessionId;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.distanceM;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.showLabel;
        return ((iHashCode10 + (num != null ? num.hashCode() : 0)) * 31) + (this.hasMobShow ? 1231 : 1237);
    }

    public String toString() {
        return "MallPoiCell(highReviews=" + this.highReviews + ", tabId=" + this.tabId + ", poiInfo=" + this.poiInfo + ", recommendPercentTag=" + this.recommendPercentTag + ", poiLabel=" + this.poiLabel + ", spuInfo=" + this.spuInfo + ", sortId=" + this.sortId + ", reqId=" + this.reqId + ", sortSessionId=" + this.sortSessionId + ", distanceM=" + this.distanceM + ", showLabel=" + this.showLabel + ", hasMobShow=" + this.hasMobShow + ')';
    }

    public final String getDistanceM() {
        return this.distanceM;
    }

    public final boolean getHasMobShow() {
        return this.hasMobShow;
    }

    public final List<HighlightVideoReviews> getHighReviews() {
        return this.highReviews;
    }

    public final MallPoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    public final String getPoiLabel() {
        return this.poiLabel;
    }

    public final String getRecommendPercentTag() {
        return this.recommendPercentTag;
    }

    public final String getReqId() {
        return this.reqId;
    }

    public final Integer getShowLabel() {
        return this.showLabel;
    }

    public final String getSortId() {
        return this.sortId;
    }

    public final String getSortSessionId() {
        return this.sortSessionId;
    }

    public final List<CommonSpuInfo> getSpuInfo() {
        return this.spuInfo;
    }

    public final Boolean getTabId() {
        return this.tabId;
    }

    public MallPoiCell() {
        this(null, null, null, null, null, null, null, null, null, GeckoXAdapter.INVALID_BUCKET_ID, null, false);
    }

    public final void setHasMobShow(boolean z) {
        this.hasMobShow = z;
    }

    public final void setRecommendPercentTag(String str) {
        this.recommendPercentTag = str;
    }

    public MallPoiCell(List<HighlightVideoReviews> list, Boolean bool, MallPoiInfo mallPoiInfo, String str, String str2, List<CommonSpuInfo> list2, String str3, String str4, String str5, String str6, Integer num, boolean z) {
        this.highReviews = list;
        this.tabId = bool;
        this.poiInfo = mallPoiInfo;
        this.recommendPercentTag = str;
        this.poiLabel = str2;
        this.spuInfo = list2;
        this.sortId = str3;
        this.reqId = str4;
        this.sortSessionId = str5;
        this.distanceM = str6;
        this.showLabel = num;
        this.hasMobShow = z;
    }
}
