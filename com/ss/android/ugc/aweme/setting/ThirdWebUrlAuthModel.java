package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class ThirdWebUrlAuthModel {

    @SerializedName("popup_link")
    public String popupLink = "";

    @SerializedName("js_link")
    public String jsLink = "";

    public final String getJsLink() {
        return this.jsLink;
    }

    public final String getPopupLink() {
        return this.popupLink;
    }

    public final void setJsLink(String str) {
        this.jsLink = str;
    }

    public final void setPopupLink(String str) {
        this.popupLink = str;
    }
}
