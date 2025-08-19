package com.ss.android.ugc.aweme.playlet.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class SeriesPopupStruct implements Serializable {

    @SerializedName("biz_info")
    public String bizInfo;

    @SerializedName("can_popup")
    public boolean canPopup;

    @SerializedName("popup_type")
    public int popupType = PopupType.FREE_WATCH.getValue();

    @SerializedName("url")
    public String url;

    public final String getBizInfo() {
        return this.bizInfo;
    }

    public final boolean getCanPopup() {
        return this.canPopup;
    }

    public final int getPopupType() {
        return this.popupType;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setBizInfo(String str) {
        this.bizInfo = str;
    }

    public final void setCanPopup(boolean z) {
        this.canPopup = z;
    }

    public final void setPopupType(int i) {
        this.popupType = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
