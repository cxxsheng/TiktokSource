package com.ss.android.ugc.aweme.fence;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;

/* loaded from: classes20.dex */
public final class NearbyC2SearchStyleConfig {

    @SerializedName("activity_btn_color")
    public CustomColorConfig activityBtnColor;

    @SerializedName("btn_color")
    public CustomColorConfig btnColor;

    @SerializedName("content_color")
    public String contentColor;

    @SerializedName("origin_color")
    public CustomColorConfig originColor;

    @SerializedName("origin_default_style")
    public Integer originDefaultStyle;

    @SerializedName("origin_img")
    public UrlStruct originImg;

    @SerializedName("scrolled_color")
    public CustomColorConfig scrolledColor;

    @SerializedName("scrolled_default_style")
    public Integer scrolledDefaultStyle;

    @SerializedName("scrolled_img")
    public UrlStruct scrolledImg;

    @SerializedName("style")
    public int style = 2;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color")
    public String textColor;

    public final CustomColorConfig getActivityBtnColor() {
        return this.activityBtnColor;
    }

    public final CustomColorConfig getBtnColor() {
        return this.btnColor;
    }

    public final String getContentColor() {
        return this.contentColor;
    }

    public final CustomColorConfig getOriginColor() {
        return this.originColor;
    }

    public final Integer getOriginDefaultStyle() {
        return this.originDefaultStyle;
    }

    public final UrlStruct getOriginImg() {
        return this.originImg;
    }

    public final CustomColorConfig getScrolledColor() {
        return this.scrolledColor;
    }

    public final Integer getScrolledDefaultStyle() {
        return this.scrolledDefaultStyle;
    }

    public final UrlStruct getScrolledImg() {
        return this.scrolledImg;
    }

    public final int getStyle() {
        return this.style;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final void setActivityBtnColor(CustomColorConfig customColorConfig) {
        this.activityBtnColor = customColorConfig;
    }

    public final void setBtnColor(CustomColorConfig customColorConfig) {
        this.btnColor = customColorConfig;
    }

    public final void setContentColor(String str) {
        this.contentColor = str;
    }

    public final void setOriginColor(CustomColorConfig customColorConfig) {
        this.originColor = customColorConfig;
    }

    public final void setOriginDefaultStyle(Integer num) {
        this.originDefaultStyle = num;
    }

    public final void setOriginImg(UrlStruct urlStruct) {
        this.originImg = urlStruct;
    }

    public final void setScrolledColor(CustomColorConfig customColorConfig) {
        this.scrolledColor = customColorConfig;
    }

    public final void setScrolledDefaultStyle(Integer num) {
        this.scrolledDefaultStyle = num;
    }

    public final void setScrolledImg(UrlStruct urlStruct) {
        this.scrolledImg = urlStruct;
    }

    public final void setStyle(int i) {
        this.style = i;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }
}
