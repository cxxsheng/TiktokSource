package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class CommodityButtonInfo implements Serializable {

    @SerializedName("bg_url")
    public String bgUrl;

    @SerializedName("button_url")
    public String buttonUrl;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName("text")
    public String text;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getBgUrl() {
        return this.bgUrl;
    }

    public final String getButtonUrl() {
        return this.buttonUrl;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setBgUrl(String str) {
        this.bgUrl = str;
    }

    public final void setButtonUrl(String str) {
        this.buttonUrl = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
