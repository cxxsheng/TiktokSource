package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class IconUrl implements Serializable {

    @SerializedName("dark")
    public UrlModel darkIconUrl;

    @SerializedName("light")
    public UrlModel lightIconUrl;

    public final UrlModel getDarkIconUrl() {
        return this.darkIconUrl;
    }

    public final UrlModel getLightIconUrl() {
        return this.lightIconUrl;
    }

    public final void setDarkIconUrl(UrlModel urlModel) {
        this.darkIconUrl = urlModel;
    }

    public final void setLightIconUrl(UrlModel urlModel) {
        this.lightIconUrl = urlModel;
    }
}
