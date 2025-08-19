package com.ss.android.ugc.aweme.commerce.service.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class VirtualPromotionBean implements Serializable {

    @SerializedName("already_buy")
    public boolean alreadyBuy;

    @SerializedName("is")
    public boolean isVirtualGoods;

    public final boolean getAlreadyBuy() {
        return this.alreadyBuy;
    }

    public final boolean isVirtualGoods() {
        return this.isVirtualGoods;
    }

    public final void setAlreadyBuy(boolean z) {
        this.alreadyBuy = z;
    }

    public final void setVirtualGoods(boolean z) {
        this.isVirtualGoods = z;
    }
}
