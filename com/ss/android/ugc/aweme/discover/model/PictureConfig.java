package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class PictureConfig implements Serializable {

    @SerializedName("size")
    public PictureSize size;

    @SerializedName("url")
    public String url;

    public final PictureSize getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setSize(PictureSize pictureSize) {
        this.size = pictureSize;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
