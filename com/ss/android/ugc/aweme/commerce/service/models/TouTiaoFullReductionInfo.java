package com.ss.android.ugc.aweme.commerce.service.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes12.dex */
public final class TouTiaoFullReductionInfo implements Serializable {

    @SerializedName("full_reduction")
    public List<String> fullReduction;

    @SerializedName("url")
    public String url;

    public final List<String> getFullReduction() {
        return this.fullReduction;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setFullReduction(List<String> list) {
        this.fullReduction = list;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
