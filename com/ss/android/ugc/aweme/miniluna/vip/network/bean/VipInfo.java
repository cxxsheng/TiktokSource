package com.ss.android.ugc.aweme.miniluna.vip.network.bean;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class VipInfo {

    @SerializedName("expire_date")
    public long expireDate;

    @SerializedName("is_vip")
    public boolean isVip;

    public final long getExpireDate() {
        return this.expireDate;
    }

    public final boolean isVip() {
        return this.isVip;
    }

    public final void setExpireDate(long j) {
        this.expireDate = j;
    }

    public final void setVip(boolean z) {
        this.isVip = z;
    }
}
