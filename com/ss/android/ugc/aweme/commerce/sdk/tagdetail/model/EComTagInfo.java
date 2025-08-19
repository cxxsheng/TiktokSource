package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class EComTagInfo implements Serializable {

    @SerializedName("apply_coupon")
    public final int applyCoupon;

    @SerializedName("is_grouping_buy")
    public final boolean isGroupingBuy;

    @SerializedName("is_multi_sku")
    public final boolean isMultiSku;

    public final int getApplyCoupon() {
        return this.applyCoupon;
    }

    public final boolean isGroupingBuy() {
        return this.isGroupingBuy;
    }

    public final boolean isMultiSku() {
        return this.isMultiSku;
    }
}
