package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes45.dex */
public final class MovieBanner implements Serializable {

    @SerializedName("image")
    public UrlModel image;

    @SerializedName("banner_url")
    public UrlModel image1;

    @SerializedName("url")
    public String url;

    @SerializedName("schema")
    public String url1;

    public final UrlModel getImage() {
        UrlModel urlModel = this.image;
        if (urlModel == null) {
            return this.image1;
        }
        return urlModel;
    }

    public final String getUrl() {
        String str = this.url;
        if (str == null) {
            return this.url1;
        }
        return str;
    }

    public final void setImage(UrlModel urlModel) {
        this.image = urlModel;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
