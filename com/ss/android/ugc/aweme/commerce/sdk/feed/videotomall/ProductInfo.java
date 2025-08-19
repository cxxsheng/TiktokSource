package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class ProductInfo implements Serializable {

    @SerializedName("bought")
    public final Boolean bought;

    @SerializedName("product_from")
    public final Integer productFrom;

    @SerializedName("product_id")
    public final String productId;

    public final Boolean getBought() {
        return this.bought;
    }

    public final Integer getProductFrom() {
        return this.productFrom;
    }

    public final String getProductId() {
        return this.productId;
    }
}
