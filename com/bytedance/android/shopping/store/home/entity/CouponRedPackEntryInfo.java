package com.bytedance.android.shopping.store.home.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public final class CouponRedPackEntryInfo extends ToolEntryInfo {

    @SerializedName("coupon_info_list")
    public final JsonElement couponInfoList;

    public final JsonElement getCouponInfoList() {
        return this.couponInfoList;
    }
}
