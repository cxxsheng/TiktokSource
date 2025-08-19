package com.ss.android.ugc.aweme.search.vision.settings;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes20.dex */
public final class PhotoSearchDynamicUrlModel {

    @SerializedName("search_entrance")
    public List<String> entrance;

    @SerializedName("url")
    public String url;

    @SerializedName("url_v3")
    public String v3Url;

    public final List<String> getEntrance() {
        return this.entrance;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getV3Url() {
        return this.v3Url;
    }

    public PhotoSearchDynamicUrlModel() {
        this(null, null, null);
    }

    public final void setEntrance(List<String> list) {
        this.entrance = list;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setV3Url(String str) {
        this.v3Url = str;
    }

    public PhotoSearchDynamicUrlModel(List<String> list, String str, String str2) {
        this.entrance = list;
        this.url = str;
        this.v3Url = str2;
    }
}
