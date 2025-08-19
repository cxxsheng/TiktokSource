package com.ss.android.ugc.aweme.sticker.live.service;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes40.dex */
public final class ForecastItem extends BaseResponse {

    @SerializedName("appointed_count")
    public int appointedCount;

    @SerializedName("live_start_time")
    public long liveStartTime;

    @SerializedName("product_count")
    public int productCount;

    @SerializedName("status")
    public int status;

    @SerializedName("forecast_id")
    public String forecastId = "";

    @SerializedName("share_link")
    public String shareLink = "";

    public final int getAppointedCount() {
        return this.appointedCount;
    }

    public final String getForecastId() {
        return this.forecastId;
    }

    public final long getLiveStartTime() {
        return this.liveStartTime;
    }

    public final int getProductCount() {
        return this.productCount;
    }

    public final String getShareLink() {
        return this.shareLink;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setAppointedCount(int i) {
        this.appointedCount = i;
    }

    public final void setForecastId(String str) {
        this.forecastId = str;
    }

    public final void setLiveStartTime(long j) {
        this.liveStartTime = j;
    }

    public final void setProductCount(int i) {
        this.productCount = i;
    }

    public final void setShareLink(String str) {
        this.shareLink = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }
}
