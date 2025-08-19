package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class TabItemData implements Serializable {

    @SerializedName("btm")
    public String btmData;

    @SerializedName("bubble_msg")
    public List<Object> bubbleMsg;

    @SerializedName("corner_mark_data")
    public List<Object> cornerMarkData;

    @SerializedName("icon_url_dark")
    public String iconUrlDark;

    @SerializedName("icon_url_dark_unselect")
    public String iconUrlDarkUnselect;

    @SerializedName("icon_url_light")
    public String iconUrlLight;

    @SerializedName("icon_url_light_unselect")
    public String iconUrlLightUnselect;

    @SerializedName("indicator_color")
    public String indicatorColor;

    @SerializedName("tab_id")
    public String tabId = "";

    @SerializedName("tab_title")
    public String tabTitle = "";

    @SerializedName("tab_container_type")
    public Integer tabContainerType = 0;

    @SerializedName("template_url")
    public String templateUrl = "";

    public final String getBtmData() {
        return this.btmData;
    }

    public final List<Object> getBubbleMsg() {
        return this.bubbleMsg;
    }

    public final List<Object> getCornerMarkData() {
        return this.cornerMarkData;
    }

    public final String getIconUrlDark() {
        return this.iconUrlDark;
    }

    public final String getIconUrlDarkUnselect() {
        return this.iconUrlDarkUnselect;
    }

    public final String getIconUrlLight() {
        return this.iconUrlLight;
    }

    public final String getIconUrlLightUnselect() {
        return this.iconUrlLightUnselect;
    }

    public final String getIndicatorColor() {
        return this.indicatorColor;
    }

    public final Integer getTabContainerType() {
        return this.tabContainerType;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getTabTitle() {
        return this.tabTitle;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public final void setBtmData(String str) {
        this.btmData = str;
    }

    public final void setBubbleMsg(List<Object> list) {
        this.bubbleMsg = list;
    }

    public final void setCornerMarkData(List<Object> list) {
        this.cornerMarkData = list;
    }

    public final void setIconUrlDark(String str) {
        this.iconUrlDark = str;
    }

    public final void setIconUrlDarkUnselect(String str) {
        this.iconUrlDarkUnselect = str;
    }

    public final void setIconUrlLight(String str) {
        this.iconUrlLight = str;
    }

    public final void setIconUrlLightUnselect(String str) {
        this.iconUrlLightUnselect = str;
    }

    public final void setIndicatorColor(String str) {
        this.indicatorColor = str;
    }

    public final void setTabContainerType(Integer num) {
        this.tabContainerType = num;
    }

    public final void setTabId(String str) {
        this.tabId = str;
    }

    public final void setTabTitle(String str) {
        this.tabTitle = str;
    }

    public final void setTemplateUrl(String str) {
        this.templateUrl = str;
    }
}
