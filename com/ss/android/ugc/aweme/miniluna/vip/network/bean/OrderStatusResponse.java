package com.ss.android.ugc.aweme.miniluna.vip.network.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;

/* loaded from: classes42.dex */
public final class OrderStatusResponse extends LunaBaseResponse {

    @SerializedName("order_id")
    public String a;

    @SerializedName("order_status")
    public int b;

    @SerializedName("order_info")
    public OrderInfo c;

    @SerializedName("vip_info")
    public VipInfo d;

    @SerializedName("payment_item_info")
    public PaymentItemInfo e;

    public final OrderInfo LJJLIIIJLJLI() {
        return this.c;
    }

    public final VipInfo LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final String getOrderId() {
        return this.a;
    }

    public final int getOrderStatus() {
        return this.b;
    }
}
