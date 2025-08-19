package com.ss.android.ugc.aweme.slide.api;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class WalletSubInfoRes {

    @SerializedName("data")
    public final WalletSubData data;

    @SerializedName("status_code")
    public int statusCode;

    public final WalletSubData getData() {
        return this.data;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }
}
