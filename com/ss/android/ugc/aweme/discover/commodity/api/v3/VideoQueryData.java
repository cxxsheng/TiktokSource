package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class VideoQueryData implements Serializable {

    @SerializedName("detection")
    public String detection;

    @SerializedName("show_url")
    public String imageUri;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("query_id")
    public String queryId;

    @SerializedName("tos_id")
    public String tosId;

    public final String getDetection() {
        return this.detection;
    }

    public final String getImageUri() {
        return this.imageUri;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getQueryId() {
        return this.queryId;
    }

    public final String getTosId() {
        return this.tosId;
    }

    public final void setDetection(String str) {
        this.detection = str;
    }

    public final void setImageUri(String str) {
        this.imageUri = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setQueryId(String str) {
        this.queryId = str;
    }

    public final void setTosId(String str) {
        this.tosId = str;
    }
}
