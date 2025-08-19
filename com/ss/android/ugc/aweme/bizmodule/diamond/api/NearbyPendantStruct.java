package com.ss.android.ugc.aweme.bizmodule.diamond.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;

/* loaded from: classes17.dex */
public final class NearbyPendantStruct {

    @SerializedName("activity_id")
    public String activityId;

    @SerializedName("img_url")
    public UrlStruct imgExpand;

    @SerializedName("img_url_small")
    public UrlStruct imgFold;

    @SerializedName("jump_schema")
    public String jumpUrl;

    @SerializedName("report_params")
    public String reportParams;

    @SerializedName("track_params")
    public String trackParams;

    @SerializedName("widget_id")
    public String widgetId;

    @SerializedName("widget_type")
    public String widgetType;

    public final String getActivityId() {
        return this.activityId;
    }

    public final UrlStruct getImgExpand() {
        return this.imgExpand;
    }

    public final UrlStruct getImgFold() {
        return this.imgFold;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getReportParams() {
        return this.reportParams;
    }

    public final String getTrackParams() {
        return this.trackParams;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public final String getWidgetType() {
        return this.widgetType;
    }

    public final void setActivityId(String str) {
        this.activityId = str;
    }

    public final void setImgExpand(UrlStruct urlStruct) {
        this.imgExpand = urlStruct;
    }

    public final void setImgFold(UrlStruct urlStruct) {
        this.imgFold = urlStruct;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setReportParams(String str) {
        this.reportParams = str;
    }

    public final void setTrackParams(String str) {
        this.trackParams = str;
    }

    public final void setWidgetId(String str) {
        this.widgetId = str;
    }

    public final void setWidgetType(String str) {
        this.widgetType = str;
    }
}
