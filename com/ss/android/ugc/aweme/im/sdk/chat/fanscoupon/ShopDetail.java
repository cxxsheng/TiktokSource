package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes39.dex */
public final class ShopDetail implements Serializable {

    @SerializedName("shop_id")
    public String shopId = "";

    @SerializedName("shop_name")
    public String shopName = "";

    @SerializedName("shop_logo")
    public String shopLogo = "";

    public final String getShopId() {
        return this.shopId;
    }

    public final String getShopLogo() {
        return this.shopLogo;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShopLogo(String str) {
        this.shopLogo = str;
    }

    public final void setShopName(String str) {
        this.shopName = str;
    }
}
