package com.bytedance.android.shopping.inflow.product.model;

import X.C0DNX;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class FeedCardCartInfo implements Serializable {
    public static final C0DNX Companion = new Object() { // from class: X.0DNX
    };
    public static final long serialVersionUID = -23713;

    @SerializedName("cart_url")
    public final String cartUrl;

    public final String getCartUrl() {
        return this.cartUrl;
    }
}
