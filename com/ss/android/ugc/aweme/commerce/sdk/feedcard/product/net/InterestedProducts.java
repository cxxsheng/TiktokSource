package com.ss.android.ugc.aweme.commerce.sdk.feedcard.product.net;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public final class InterestedProducts {

    @SerializedName("grass_time")
    public final Long grassTime;

    @SerializedName("grass_type")
    public final String grassType;

    @SerializedName("product_id")
    public final String productId;

    public final Long getGrassTime() {
        return this.grassTime;
    }

    public final String getGrassType() {
        return this.grassType;
    }

    public final String getProductId() {
        return this.productId;
    }
}
