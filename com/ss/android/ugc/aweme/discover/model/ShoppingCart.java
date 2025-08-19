package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class ShoppingCart implements Serializable {

    @SerializedName("btm_id")
    public String btmId;

    @SerializedName("shopping_cart_list_schema")
    public String cartSchema;

    @SerializedName("icon_url")
    public String iconUrl = "";

    @SerializedName("add_to_cart_schema")
    public String addToCartSchema = "";

    public final String getAddToCartSchema() {
        return this.addToCartSchema;
    }

    public final String getBtmId() {
        return this.btmId;
    }

    public final String getCartSchema() {
        return this.cartSchema;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final void setAddToCartSchema(String str) {
        this.addToCartSchema = str;
    }

    public final void setBtmId(String str) {
        this.btmId = str;
    }

    public final void setCartSchema(String str) {
        this.cartSchema = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }
}
