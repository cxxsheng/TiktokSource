package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class ContentStruct implements Serializable {

    @SerializedName("image")
    public final ImageInfoStruct iconUrl;

    @SerializedName("text")
    public final String text = "";

    @SerializedName("links")
    public final List<LinkStruct> links = new ArrayList();

    public final ImageInfoStruct getIconUrl() {
        return this.iconUrl;
    }

    public final List<LinkStruct> getLinks() {
        return this.links;
    }

    public final String getText() {
        return this.text;
    }
}
