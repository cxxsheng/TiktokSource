package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class ShowCreatorLicense {

    @SerializedName("click_type")
    public Integer clickType;

    @SerializedName("popup_content")
    public String popupContent;

    @SerializedName("popup_interval")
    public Integer popupInterval;

    @SerializedName("popup_linkText")
    public String popupLinktext;

    @SerializedName("popup_msg")
    public String popupMsg;

    @SerializedName("popup_times_limit")
    public Integer popupTimesLimit;

    @SerializedName("popup_title")
    public String popupTitle;

    @SerializedName("popup_url")
    public String popupUrl;

    @SerializedName("show")
    public Integer show;

    public Integer getClickType() throws NullValueException {
        Integer num = this.clickType;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String getPopupContent() throws NullValueException {
        String str = this.popupContent;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Integer getPopupInterval() throws NullValueException {
        Integer num = this.popupInterval;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String getPopupLinktext() throws NullValueException {
        String str = this.popupLinktext;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getPopupMsg() throws NullValueException {
        String str = this.popupMsg;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Integer getPopupTimesLimit() throws NullValueException {
        Integer num = this.popupTimesLimit;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String getPopupTitle() throws NullValueException {
        String str = this.popupTitle;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getPopupUrl() throws NullValueException {
        String str = this.popupUrl;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Integer getShow() throws NullValueException {
        Integer num = this.show;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
