package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class PromotionRecommendResponse implements Serializable {

    @SerializedName("log_pb")
    public final PromotionLogPbData logPb;

    @SerializedName("products")
    public List<RecommendInShopProductStruct> products;

    @SerializedName("shop_url")
    public final String shopUrl;

    @SerializedName("status_code")
    public Integer statusCode;

    public final PromotionLogPbData getLogPb() {
        return this.logPb;
    }

    public final List<RecommendInShopProductStruct> getProducts() {
        return this.products;
    }

    public final String getShopUrl() {
        return this.shopUrl;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final void setProducts(List<RecommendInShopProductStruct> list) {
        this.products = list;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }
}
