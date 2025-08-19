package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes42.dex */
public final class ReasonIconStruct implements Serializable {

    @SerializedName("BlackUri")
    public final String blackUri;

    @SerializedName("BlackUrls")
    public final List<String> blackUrls;

    @SerializedName("LiteUri")
    public final String liteUri;

    @SerializedName("LiteUrls")
    public final List<String> liteUrls;

    public final String getBlackUri() {
        return this.blackUri;
    }

    public final List<String> getBlackUrls() {
        return this.blackUrls;
    }

    public final String getLiteUri() {
        return this.liteUri;
    }

    public final List<String> getLiteUrls() {
        return this.liteUrls;
    }
}
