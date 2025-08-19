package com.ss.android.ugc.aweme.commerce.service.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class PriceInfo implements Serializable {

    @SerializedName("effective_max_price")
    public Long maxPrice;

    @SerializedName("effective_min_price")
    public Long minPrice;

    @SerializedName("price")
    public Long price;

    @SerializedName("price_tracking_info")
    public final String priceTrackingInfo;

    public final Long getMaxPrice() {
        return this.maxPrice;
    }

    public final Long getMinPrice() {
        return this.minPrice;
    }

    public final Long getPrice() {
        return this.price;
    }

    public final String getPriceTrackingInfo() {
        return this.priceTrackingInfo;
    }

    public final void setMaxPrice(Long l) {
        this.maxPrice = l;
    }

    public final void setMinPrice(Long l) {
        this.minPrice = l;
    }

    public final void setPrice(Long l) {
        this.price = l;
    }
}
