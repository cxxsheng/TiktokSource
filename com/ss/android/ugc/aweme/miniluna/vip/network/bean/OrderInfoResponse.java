package com.ss.android.ugc.aweme.miniluna.vip.network.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;

/* loaded from: classes42.dex */
public final class OrderInfoResponse extends LunaBaseResponse {

    @SerializedName("payment_data")
    public final String a;

    @SerializedName("order_id")
    public String b;

    @SerializedName("amount")
    public Integer c;

    @SerializedName("pcs_order_id")
    public String d;

    @SerializedName("payment_data_type")
    public String e;

    @SerializedName("order_create_status")
    public Integer f;

    @SerializedName("pay_type")
    public String g;

    public final Integer LJJLIIIJLJLI() {
        return this.c;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.f;
    }

    public final String LJJLIIJ() {
        return this.a;
    }

    public final String LJJLJ() {
        return this.g;
    }

    public final String LJJLJLI() {
        return this.e;
    }

    public final String getOrderId() {
        return this.b;
    }
}
