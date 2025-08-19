package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class IconRecommendendArea implements Serializable {

    @SerializedName("arrow_color")
    public String arrowColor;

    @SerializedName("bg_config")
    public RecommendBackgroundConfig bgConfig;

    @SerializedName("extra_info")
    public CommonText extraInfo;

    @SerializedName("icon_left")
    public UrlConfig iconLeft;

    @SerializedName("log_info")
    public LogInfo logInfo;

    @SerializedName("main_info")
    public CommonText mainInfo;

    @SerializedName("schema")
    public String schema;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("show_arrow")
    public Boolean showArrow;

    @SerializedName("tag")
    public CommonText tag;

    public final String getArrowColor() {
        return this.arrowColor;
    }

    public final RecommendBackgroundConfig getBgConfig() {
        return this.bgConfig;
    }

    public final CommonText getExtraInfo() {
        return this.extraInfo;
    }

    public final UrlConfig getIconLeft() {
        return this.iconLeft;
    }

    public final LogInfo getLogInfo() {
        return this.logInfo;
    }

    public final CommonText getMainInfo() {
        return this.mainInfo;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final Boolean getShowArrow() {
        return this.showArrow;
    }

    public final CommonText getTag() {
        return this.tag;
    }

    public final void setArrowColor(String str) {
        this.arrowColor = str;
    }

    public final void setBgConfig(RecommendBackgroundConfig recommendBackgroundConfig) {
        this.bgConfig = recommendBackgroundConfig;
    }

    public final void setExtraInfo(CommonText commonText) {
        this.extraInfo = commonText;
    }

    public final void setIconLeft(UrlConfig urlConfig) {
        this.iconLeft = urlConfig;
    }

    public final void setLogInfo(LogInfo logInfo) {
        this.logInfo = logInfo;
    }

    public final void setMainInfo(CommonText commonText) {
        this.mainInfo = commonText;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShowArrow(Boolean bool) {
        this.showArrow = bool;
    }

    public final void setTag(CommonText commonText) {
        this.tag = commonText;
    }
}
