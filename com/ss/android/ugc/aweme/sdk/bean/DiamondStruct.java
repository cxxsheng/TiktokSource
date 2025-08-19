package com.ss.android.ugc.aweme.sdk.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class DiamondStruct {

    @SerializedName("describe")
    public String describe;

    @SerializedName("diamond_count")
    public int diamondCount;

    @SerializedName("exchange_price")
    public int exchangePrice;

    @SerializedName("giving_count")
    public int givingCount;

    @SerializedName("iap_id")
    public String iapId;

    @SerializedName("id")
    public int id;

    @SerializedName("price")
    public int price;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiamondStruct{id=");
        sb.append(this.id);
        sb.append(", iapId='");
        sb.append(this.iapId);
        sb.append('\'');
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", exchangePrice=");
        sb.append(this.exchangePrice);
        sb.append(", diamondCount=");
        sb.append(this.diamondCount);
        sb.append(", givingCount=");
        sb.append(this.givingCount);
        sb.append(", describe='");
        sb.append(this.describe);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
