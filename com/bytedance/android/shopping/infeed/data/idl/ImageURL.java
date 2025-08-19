package com.bytedance.android.shopping.infeed.data.idl;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class ImageURL implements Serializable {

    @SerializedName("height")
    public final Integer height;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url_list")
    public List<String> urlList;

    @SerializedName("width")
    public final Integer width;

    public final Integer getHeight() {
        return this.height;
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

    public ImageURL() {
        this(null, null, null, null);
    }

    public final void setUrlList(List<String> list) {
        this.urlList = list;
    }

    public ImageURL(String str, List<String> list, Integer num, Integer num2) {
        this.uri = str;
        this.urlList = list;
        this.width = num;
        this.height = num2;
    }
}
