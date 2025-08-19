package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentZeroPanelInfo implements Serializable {

    @SerializedName("icon_url_dark")
    public String iconUrlDark;

    @SerializedName("icon_url_light")
    public String iconUrlLight;

    @SerializedName("biz")
    public String zeroPanelBiz;

    @SerializedName("btn_text")
    public String zeroPanelBtnText;

    @SerializedName("style")
    public Integer zeroPanelStyle;

    @SerializedName("text")
    public String zeroPanelText;

    @SerializedName("url")
    public String zeroPanelUrl;

    @SerializedName("url_text")
    public String zeroPanelUrlText;

    public final String getIconUrlDark() {
        return this.iconUrlDark;
    }

    public final String getIconUrlLight() {
        return this.iconUrlLight;
    }

    public final String getZeroPanelBiz() {
        return this.zeroPanelBiz;
    }

    public final String getZeroPanelBtnText() {
        return this.zeroPanelBtnText;
    }

    public final Integer getZeroPanelStyle() {
        return this.zeroPanelStyle;
    }

    public final String getZeroPanelText() {
        return this.zeroPanelText;
    }

    public final String getZeroPanelUrl() {
        return this.zeroPanelUrl;
    }

    public final String getZeroPanelUrlText() {
        return this.zeroPanelUrlText;
    }

    public final void setIconUrlDark(String str) {
        this.iconUrlDark = str;
    }

    public final void setIconUrlLight(String str) {
        this.iconUrlLight = str;
    }

    public final void setZeroPanelBiz(String str) {
        this.zeroPanelBiz = str;
    }

    public final void setZeroPanelBtnText(String str) {
        this.zeroPanelBtnText = str;
    }

    public final void setZeroPanelStyle(Integer num) {
        this.zeroPanelStyle = num;
    }

    public final void setZeroPanelText(String str) {
        this.zeroPanelText = str;
    }

    public final void setZeroPanelUrl(String str) {
        this.zeroPanelUrl = str;
    }

    public final void setZeroPanelUrlText(String str) {
        this.zeroPanelUrlText = str;
    }
}
