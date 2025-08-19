package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class LimitPurchaseData implements Serializable {

    @SerializedName("cumulative_max")
    public final String cumulativeMax;

    @SerializedName("has_unpay_order")
    public final Boolean hasUnpaidOrder;

    @SerializedName("is_limit")
    public final Boolean isLimit;

    @SerializedName("limit_msg")
    public final String limitMsg;

    @SerializedName("max_num")
    public final String maxNum;

    @SerializedName("min_num")
    public final String minNum;

    @SerializedName("order_id")
    public final String orderId;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("sku_id")
    public final String skuId;

    @SerializedName("surplus_num")
    public final String surplusNum;

    @SerializedName("url")
    public final String unpaidOrderUrl;

    @SerializedName("used_num")
    public final String usedNum;

    public final String getCumulativeMax() {
        return this.cumulativeMax;
    }

    public final Boolean getHasUnpaidOrder() {
        return this.hasUnpaidOrder;
    }

    public final String getLimitMsg() {
        return this.limitMsg;
    }

    public final String getMaxNum() {
        return this.maxNum;
    }

    public final String getMinNum() {
        return this.minNum;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final String getSurplusNum() {
        return this.surplusNum;
    }

    public final String getUnpaidOrderUrl() {
        return this.unpaidOrderUrl;
    }

    public final String getUsedNum() {
        return this.usedNum;
    }

    public final Boolean isLimit() {
        return this.isLimit;
    }
}
