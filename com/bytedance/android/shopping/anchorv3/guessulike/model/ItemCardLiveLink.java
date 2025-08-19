package com.bytedance.android.shopping.anchorv3.guessulike.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ItemCardLiveLink implements Serializable {

    @SerializedName("live")
    public final String liveSchema;

    @SerializedName("live_with_product")
    public final String productSchema;

    public final String getLiveSchema() {
        return this.liveSchema;
    }

    public final String getProductSchema() {
        return this.productSchema;
    }
}
