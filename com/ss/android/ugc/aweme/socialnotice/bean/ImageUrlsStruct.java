package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class ImageUrlsStruct implements Serializable {

    @SerializedName("image_url_first")
    public UrlModel firstUrl;

    @SerializedName("image_url_second")
    public UrlModel secondUrl;

    public final UrlModel getFirstUrl() {
        return this.firstUrl;
    }

    public final UrlModel getSecondUrl() {
        return this.secondUrl;
    }

    public final void setFirstUrl(UrlModel urlModel) {
        this.firstUrl = urlModel;
    }

    public final void setSecondUrl(UrlModel urlModel) {
        this.secondUrl = urlModel;
    }
}
