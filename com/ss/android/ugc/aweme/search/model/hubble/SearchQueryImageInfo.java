package com.ss.android.ugc.aweme.search.model.hubble;

import X.C1167220gN3;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class SearchQueryImageInfo implements Serializable {
    public static final C1167220gN3 Companion = new Object() { // from class: X.0gN3
    };

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_list")
    public List<String> urlList;

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final UrlModel toUrlModel() {
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(this.uri);
        urlModel.setUrlList(this.urlList);
        return urlModel;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final void setUrlList(List<String> list) {
        this.urlList = list;
    }
}
