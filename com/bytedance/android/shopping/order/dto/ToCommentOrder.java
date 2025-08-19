package com.bytedance.android.shopping.order.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class ToCommentOrder implements Serializable {

    @SerializedName("order_id")
    public final String orderId;

    @SerializedName("product")
    public final Product product;

    @SerializedName("sku")
    public final String sku;

    public final String getOrderId() {
        return this.orderId;
    }

    public final Product getProduct() {
        return this.product;
    }

    public final String getSku() {
        return this.sku;
    }

    public ToCommentOrder() {
        this(null, "", "");
    }

    public ToCommentOrder(Product product, String str, String str2) {
        this.product = product;
        this.orderId = str;
        this.sku = str2;
    }
}
