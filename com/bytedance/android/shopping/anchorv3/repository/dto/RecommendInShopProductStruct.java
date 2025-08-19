package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrice;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class RecommendInShopProductStruct implements Serializable {

    @SerializedName("additional_info")
    public AdditionalInfoStruct additionalInfo;

    @SerializedName("base_info")
    public PromotionReInShopProductStruct baseInfo;

    @SerializedName("price")
    public final PromotionProductPrice price;

    @SerializedName("shop_url")
    public final String shopUrl;

    public final AdditionalInfoStruct getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final PromotionReInShopProductStruct getBaseInfo() {
        return this.baseInfo;
    }

    public final PromotionProductPrice getPrice() {
        return this.price;
    }

    public final String getShopUrl() {
        return this.shopUrl;
    }

    public final void setAdditionalInfo(AdditionalInfoStruct additionalInfoStruct) {
        this.additionalInfo = additionalInfoStruct;
    }

    public final void setBaseInfo(PromotionReInShopProductStruct promotionReInShopProductStruct) {
        this.baseInfo = promotionReInShopProductStruct;
    }
}
