package com.ss.android.ugc.aweme.miniluna.vip.network.bean;

import X.C1A9C;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;

/* loaded from: classes42.dex */
public final class OrderInfoResponseV2 extends LunaBaseResponse {
    public static final C1A9C Companion = new Object() { // from class: X.1A9C
    };

    @SerializedName("android_pay")
    public AndroidPay androidPay;

    @SerializedName("order_id")
    public String orderId;

    public final AndroidPay getAndroidPay() {
        return this.androidPay;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final void setAndroidPay(AndroidPay androidPay) {
        this.androidPay = androidPay;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }
}
