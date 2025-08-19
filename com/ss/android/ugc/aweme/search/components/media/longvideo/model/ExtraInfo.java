package com.ss.android.ugc.aweme.search.components.media.longvideo.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public final class ExtraInfo {

    @SerializedName("is_collected")
    public Boolean isCollected;

    @SerializedName("skip_ad")
    public Boolean isSkipAd;

    @SerializedName("pop_up")
    public Boolean popUp;

    @SerializedName("title_after")
    public String titleAfter;

    @SerializedName("title_before")
    public String titleBefore;

    @SerializedName("watermark_url")
    public String watermarkUrl;

    public final Boolean getPopUp() {
        return this.popUp;
    }

    public final String getTitleAfter() {
        return this.titleAfter;
    }

    public final String getTitleBefore() {
        return this.titleBefore;
    }

    public final String getWatermarkUrl() {
        return this.watermarkUrl;
    }

    public final Boolean isCollected() {
        return this.isCollected;
    }

    public final Boolean isSkipAd() {
        return this.isSkipAd;
    }

    public ExtraInfo() {
        Boolean bool = Boolean.FALSE;
        this.popUp = bool;
        this.isCollected = bool;
        this.isSkipAd = bool;
    }

    public final void setCollected(Boolean bool) {
        this.isCollected = bool;
    }

    public final void setPopUp(Boolean bool) {
        this.popUp = bool;
    }

    public final void setSkipAd(Boolean bool) {
        this.isSkipAd = bool;
    }

    public final void setTitleAfter(String str) {
        this.titleAfter = str;
    }

    public final void setTitleBefore(String str) {
        this.titleBefore = str;
    }

    public final void setWatermarkUrl(String str) {
        this.watermarkUrl = str;
    }
}
