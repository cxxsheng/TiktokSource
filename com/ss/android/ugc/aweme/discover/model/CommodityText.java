package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class CommodityText implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("background")
    public CommodityButtonInfo background;

    @SerializedName("left_content")
    public CommodityButtonInfo leftContent;

    @SerializedName("right_content")
    public CommodityButtonInfo rightContent;

    @SerializedName("schema")
    public String schema;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName("text_type")
    public String textType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public String type;

    @SerializedName("ui_style_version")
    public Integer uiStyleVersion;

    @SerializedName("up_title")
    public String upTitle;

    public static final class Companion {
    }

    public final CommodityButtonInfo getBackground() {
        return this.background;
    }

    public final CommodityButtonInfo getLeftContent() {
        return this.leftContent;
    }

    public final CommodityButtonInfo getRightContent() {
        return this.rightContent;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTextType() {
        return this.textType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final Integer getUiStyleVersion() {
        return this.uiStyleVersion;
    }

    public final String getUpTitle() {
        return this.upTitle;
    }

    public final void setBackground(CommodityButtonInfo commodityButtonInfo) {
        this.background = commodityButtonInfo;
    }

    public final void setLeftContent(CommodityButtonInfo commodityButtonInfo) {
        this.leftContent = commodityButtonInfo;
    }

    public final void setRightContent(CommodityButtonInfo commodityButtonInfo) {
        this.rightContent = commodityButtonInfo;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTextType(String str) {
        this.textType = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUiStyleVersion(Integer num) {
        this.uiStyleVersion = num;
    }

    public final void setUpTitle(String str) {
        this.upTitle = str;
    }
}
