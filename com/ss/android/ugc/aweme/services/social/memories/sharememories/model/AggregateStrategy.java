package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes9.dex */
public final class AggregateStrategy implements Serializable {

    @SerializedName("sort_create_time")
    public Boolean assetSortCreateTime;

    @SerializedName("aggregated_date_range")
    public String dateRanges;

    @SerializedName("max_assets_count")
    public Integer maxAssetsCount;

    @SerializedName("max_scan_photo_count")
    public Integer maxScanPhotoCount;

    @SerializedName("max_video_duration")
    public Integer maxVideoDuration;

    @SerializedName("tag_weight_list")
    public List<AggregateTagWeight> tagWeightList;

    @SerializedName("past_type")
    public Integer awemeQueryType = 0;

    @SerializedName("aggregate_video")
    public boolean aggregateVideo = true;

    @SerializedName("aggregate_image")
    public boolean aggregateImage = true;

    public final boolean getAggregateImage() {
        return this.aggregateImage;
    }

    public final boolean getAggregateVideo() {
        return this.aggregateVideo;
    }

    public final Boolean getAssetSortCreateTime() {
        return this.assetSortCreateTime;
    }

    public final Integer getAwemeQueryType() {
        return this.awemeQueryType;
    }

    public final String getDateRanges() {
        return this.dateRanges;
    }

    public final Integer getMaxAssetsCount() {
        return this.maxAssetsCount;
    }

    public final Integer getMaxScanPhotoCount() {
        return this.maxScanPhotoCount;
    }

    public final Integer getMaxVideoDuration() {
        return this.maxVideoDuration;
    }

    public final List<AggregateTagWeight> getTagWeightList() {
        return this.tagWeightList;
    }

    public final void setAggregateImage(boolean z) {
        this.aggregateImage = z;
    }

    public final void setAggregateVideo(boolean z) {
        this.aggregateVideo = z;
    }

    public final void setAssetSortCreateTime(Boolean bool) {
        this.assetSortCreateTime = bool;
    }

    public final void setAwemeQueryType(Integer num) {
        this.awemeQueryType = num;
    }

    public final void setDateRanges(String str) {
        this.dateRanges = str;
    }

    public final void setMaxAssetsCount(Integer num) {
        this.maxAssetsCount = num;
    }

    public final void setMaxScanPhotoCount(Integer num) {
        this.maxScanPhotoCount = num;
    }

    public final void setMaxVideoDuration(Integer num) {
        this.maxVideoDuration = num;
    }

    public final void setTagWeightList(List<AggregateTagWeight> list) {
        this.tagWeightList = list;
    }
}
