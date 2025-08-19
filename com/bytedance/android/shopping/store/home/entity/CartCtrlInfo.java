package com.bytedance.android.shopping.store.home.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class CartCtrlInfo implements Serializable {

    @SerializedName("native_storage")
    public final String nativeStorage;

    @SerializedName("status")
    public Integer shopCartStatus = 0;

    @SerializedName("slide_remain_milliseconds")
    public Integer remainMilliseconds = 0;

    @SerializedName("slide_latency_milliseconds")
    public Integer latencySeconds = 0;

    public final Integer getLatencySeconds() {
        return this.latencySeconds;
    }

    public final String getNativeStorage() {
        return this.nativeStorage;
    }

    public final Integer getRemainMilliseconds() {
        return this.remainMilliseconds;
    }

    public final Integer getShopCartStatus() {
        return this.shopCartStatus;
    }

    public final void setLatencySeconds(Integer num) {
        this.latencySeconds = num;
    }

    public final void setRemainMilliseconds(Integer num) {
        this.remainMilliseconds = num;
    }

    public final void setShopCartStatus(Integer num) {
        this.shopCartStatus = num;
    }
}
