package com.ss.android.ugc.aweme.miniluna.vip.network.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;

/* loaded from: classes42.dex */
public final class ValidateResponse extends LunaBaseResponse {

    @SerializedName("album")
    public Album album;

    @SerializedName("assets")
    public Assets assets;

    @SerializedName("order_id")
    public String orderId;

    @SerializedName("order_status")
    public int orderStatus;

    @SerializedName("product_type")
    public Integer productType;

    public final Album getAlbum() {
        return this.album;
    }

    public final Assets getAssets() {
        return this.assets;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final int getOrderStatus() {
        return this.orderStatus;
    }

    public final Integer getProductType() {
        return this.productType;
    }

    public final void setAlbum(Album album) {
        this.album = album;
    }

    public final void setAssets(Assets assets) {
        this.assets = assets;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setOrderStatus(int i) {
        this.orderStatus = i;
    }

    public final void setProductType(Integer num) {
        this.productType = num;
    }
}
