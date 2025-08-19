package com.bytedance.android.shopping.api.ultimate;

import com.bytedance.android.ec.model.sku.SkuParams;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes53.dex */
public final class UltimateBuyParams implements Serializable {

    @SerializedName("is_single_sku")
    public final int isSingleSku;

    @SerializedName("order_ex_params")
    public final UltimateBuyOrderExParams orderExParams;

    @SerializedName("sku_ex_params")
    public Map<String, Object> skuExParams;

    @SerializedName("sku_params")
    public final SkuParams skuParams;

    @SerializedName("ultimate_buy_type")
    public final int ultimateBuyType;

    @SerializedName("ultimate_buy_version")
    public final Integer ultimateBuyVersion;

    public final UltimateBuyOrderExParams getOrderExParams() {
        return this.orderExParams;
    }

    public final Map<String, Object> getSkuExParams() {
        return this.skuExParams;
    }

    public final SkuParams getSkuParams() {
        return this.skuParams;
    }

    public final int getUltimateBuyType() {
        return this.ultimateBuyType;
    }

    public final Integer getUltimateBuyVersion() {
        return this.ultimateBuyVersion;
    }

    public final int isSingleSku() {
        return this.isSingleSku;
    }

    public final void setSkuExParams(Map<String, Object> map) {
        this.skuExParams = map;
    }

    public UltimateBuyParams(UltimateBuyOrderExParams ultimateBuyOrderExParams, Map<String, Object> map, int i, int i2, SkuParams skuParams, Integer num) {
        this.orderExParams = ultimateBuyOrderExParams;
        this.skuExParams = map;
        this.ultimateBuyType = i;
        this.isSingleSku = i2;
        this.skuParams = skuParams;
        this.ultimateBuyVersion = num;
    }
}
