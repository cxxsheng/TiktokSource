package com.ss.android.ugc.aweme.commerce.service.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class CommerceButton implements Serializable {

    @SerializedName("open_app_url")
    public String openAppUrl;

    @SerializedName("small_app_url")
    public String smallAppUrl;

    @SerializedName("text")
    public List<String> text;

    @SerializedName("toast")
    public String toast;

    @SerializedName("h5_url")
    public String webUrl;

    public final String getOpenAppUrl() {
        return this.openAppUrl;
    }

    public final String getSmallAppUrl() {
        return this.smallAppUrl;
    }

    public final List<String> getText() {
        return this.text;
    }

    public final String getToast() {
        return this.toast;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public final void setOpenAppUrl(String str) {
        this.openAppUrl = str;
    }

    public final void setSmallAppUrl(String str) {
        this.smallAppUrl = str;
    }

    public final void setText(List<String> list) {
        this.text = list;
    }

    public final void setToast(String str) {
        this.toast = str;
    }

    public final void setWebUrl(String str) {
        this.webUrl = str;
    }
}
