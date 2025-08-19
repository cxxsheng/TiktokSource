package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes27.dex */
public final class LiveLocalLifeImageInfo implements Serializable {

    @SerializedName("height")
    public int height;

    @SerializedName("web_uri")
    public String webUri;

    @SerializedName("web_url")
    public String webUrl;

    @SerializedName("width")
    public int width;

    public final int getHeight() {
        return this.height;
    }

    public final String getWebUri() {
        return this.webUri;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setWebUri(String str) {
        this.webUri = str;
    }

    public final void setWebUrl(String str) {
        this.webUrl = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }
}
