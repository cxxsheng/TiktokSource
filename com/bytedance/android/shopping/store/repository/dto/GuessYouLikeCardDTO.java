package com.bytedance.android.shopping.store.repository.dto;

import X.C604900NhF;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class GuessYouLikeCardDTO implements Serializable {

    @SerializedName("card_type")
    public final Integer cardType;

    @SerializedName("line")
    public final DividingLineDTO line;

    @SerializedName("multi_shop")
    public final List<ShopCardDTO> multiShop;

    @SerializedName("product")
    public final C604900NhF product;

    @SerializedName("shop")
    public final ShopCardDTO shop;

    public final Integer getCardType() {
        return this.cardType;
    }

    public final DividingLineDTO getLine() {
        return this.line;
    }

    public final List<ShopCardDTO> getMultiShop() {
        return this.multiShop;
    }

    public final C604900NhF getProduct() {
        return this.product;
    }

    public final ShopCardDTO getShop() {
        return this.shop;
    }
}
