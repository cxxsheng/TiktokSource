package com.bytedance.locallife.model.poi.resp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class SimplePoiInfoStruct implements Serializable {

    @SerializedName("collect_count")
    public long collectCount;

    @SerializedName("collect_status")
    public long collectStatus;

    @SerializedName("cover")
    public PoiImageUrlModel cover;

    @SerializedName("option_name")
    public String optionName;

    @SerializedName("address_info")
    public PoiAddress poiAddress;

    @SerializedName("poi_backend_type")
    public PoiBackendType poiBackendType;

    @SerializedName("schema")
    public String poiDetailSchema;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("poi_rank_desc")
    public String poiRankDesc;

    @SerializedName("rank_score")
    public long rankScore;

    @SerializedName("tracker_params")
    public String trackerParams;

    public final long getCollectCount() {
        return this.collectCount;
    }

    public final long getCollectStatus() {
        return this.collectStatus;
    }

    public final PoiImageUrlModel getCover() {
        return this.cover;
    }

    public final String getOptionName() {
        return this.optionName;
    }

    public final PoiAddress getPoiAddress() {
        return this.poiAddress;
    }

    public final PoiBackendType getPoiBackendType() {
        return this.poiBackendType;
    }

    public final String getPoiDetailSchema() {
        return this.poiDetailSchema;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getPoiRankDesc() {
        return this.poiRankDesc;
    }

    public final long getRankScore() {
        return this.rankScore;
    }

    public final String getTrackerParams() {
        return this.trackerParams;
    }

    public final String getCityCode() {
        String str;
        PoiAddress poiAddress = this.poiAddress;
        if (poiAddress == null || (str = poiAddress.cityCode) == null) {
            return "";
        }
        return str;
    }

    public final String getPoiBackendTypeCode() {
        String code;
        PoiBackendType poiBackendType = this.poiBackendType;
        if (poiBackendType == null || (code = poiBackendType.getCode()) == null) {
            return "";
        }
        return code;
    }

    public final boolean isCollected() {
        if (this.collectStatus == 1) {
            return true;
        }
        return false;
    }

    public final void setCollectCount(long j) {
        this.collectCount = j;
    }

    public final void setCollectStatus(long j) {
        this.collectStatus = j;
    }

    public final void setCover(PoiImageUrlModel poiImageUrlModel) {
        this.cover = poiImageUrlModel;
    }

    public final void setOptionName(String str) {
        this.optionName = str;
    }

    public final void setPoiAddress(PoiAddress poiAddress) {
        this.poiAddress = poiAddress;
    }

    public final void setPoiBackendType(PoiBackendType poiBackendType) {
        this.poiBackendType = poiBackendType;
    }

    public final void setPoiDetailSchema(String str) {
        this.poiDetailSchema = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public final void setPoiRankDesc(String str) {
        this.poiRankDesc = str;
    }

    public final void setRankScore(long j) {
        this.rankScore = j;
    }

    public final void setTrackerParams(String str) {
        this.trackerParams = str;
    }
}
