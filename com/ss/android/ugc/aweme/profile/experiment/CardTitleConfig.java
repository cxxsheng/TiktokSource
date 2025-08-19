package com.ss.android.ugc.aweme.profile.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class CardTitleConfig implements Serializable {

    @SerializedName("button_title")
    public String buttonText;
    public String eventTracking;
    public UrlModel iconUrl;

    @SerializedName("main_title")
    public String mainTitle;

    @SerializedName("sub_title")
    public String subTitle;

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getEventTracking() {
        return this.eventTracking;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final String getMainTitle() {
        return this.mainTitle;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setEventTracking(String str) {
        this.eventTracking = str;
    }

    public final void setIconUrl(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public final void setMainTitle(String str) {
        this.mainTitle = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }
}
