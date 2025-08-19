package com.ss.android.ugc.aweme.ad.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes18.dex */
public final class DouPlusShareAnimModel {

    @SerializedName("dark_mode")
    public UrlModel darkModeAnimModel;

    @SerializedName("light_mode")
    public UrlModel lightModeAnimModel;

    public final UrlModel getDarkModeAnimModel() {
        return this.darkModeAnimModel;
    }

    public final UrlModel getLightModeAnimModel() {
        return this.lightModeAnimModel;
    }

    public DouPlusShareAnimModel() {
        this(null, null);
    }

    public final void setDarkModeAnimModel(UrlModel urlModel) {
        this.darkModeAnimModel = urlModel;
    }

    public final void setLightModeAnimModel(UrlModel urlModel) {
        this.lightModeAnimModel = urlModel;
    }

    public DouPlusShareAnimModel(UrlModel urlModel, UrlModel urlModel2) {
        this.lightModeAnimModel = urlModel;
        this.darkModeAnimModel = urlModel2;
    }
}
