package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class PicUrl implements Serializable {

    @SerializedName("dark")
    public UrlPath darkUrl;

    @SerializedName("light")
    public UrlPath lightUrl;

    public final UrlPath getDarkUrl() {
        return this.darkUrl;
    }

    public final UrlPath getLightUrl() {
        return this.lightUrl;
    }

    public final void setDarkUrl(UrlPath urlPath) {
        this.darkUrl = urlPath;
    }

    public final void setLightUrl(UrlPath urlPath) {
        this.lightUrl = urlPath;
    }
}
