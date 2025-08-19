package com.ss.android.ugc.aweme.im.sdk.chat.model.plog;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class PlogImageUrlModel implements Serializable {

    @SerializedName("height")
    public Integer height;

    @SerializedName("orientation")
    public Integer orientation;

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_list")
    public List<String> urlList;

    @SerializedName("width")
    public Integer width;

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getOrientation() {
        return this.orientation;
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setOrientation(Integer num) {
        this.orientation = num;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final void setUrlList(List<String> list) {
        this.urlList = list;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }
}
