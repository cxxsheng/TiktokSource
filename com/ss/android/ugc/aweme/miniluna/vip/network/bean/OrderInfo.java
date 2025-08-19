package com.ss.android.ugc.aweme.miniluna.vip.network.bean;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class OrderInfo {

    @SerializedName("paid_amount")
    public int amount;

    public final int getAmount() {
        return this.amount;
    }

    public final void setAmount(int i) {
        this.amount = i;
    }
}
