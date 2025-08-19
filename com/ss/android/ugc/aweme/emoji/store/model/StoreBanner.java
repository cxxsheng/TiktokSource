package com.ss.android.ugc.aweme.emoji.store.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class StoreBanner {

    @SerializedName("banner_url")
    public String bannerUrl;

    @SerializedName("display_name")
    public String displayName;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("open_url_type")
    public String openUrlType;

    @SerializedName("width")
    public Integer bannerWidth = -1;

    @SerializedName("height")
    public Integer bannerHeight = -1;

    public final Integer getBannerHeight() {
        return this.bannerHeight;
    }

    public final String getBannerUrl() {
        return this.bannerUrl;
    }

    public final Integer getBannerWidth() {
        return this.bannerWidth;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getOpenUrlType() {
        return this.openUrlType;
    }

    public final void setBannerHeight(Integer num) {
        this.bannerHeight = num;
    }

    public final void setBannerUrl(String str) {
        this.bannerUrl = str;
    }

    public final void setBannerWidth(Integer num) {
        this.bannerWidth = num;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setOpenUrlType(String str) {
        this.openUrlType = str;
    }
}
