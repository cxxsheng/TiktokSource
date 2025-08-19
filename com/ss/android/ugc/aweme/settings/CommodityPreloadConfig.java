package com.ss.android.ugc.aweme.settings;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class CommodityPreloadConfig implements Serializable {

    @SerializedName("content_double")
    public TabPreloadConfig contentDouble;

    @SerializedName("ecomLive")
    public TabPreloadConfig ecomLive;

    @SerializedName("goods_double")
    public TabPreloadConfig goodsDouble;

    @SerializedName("goods_single")
    public TabPreloadConfig goodsSingle;

    @SerializedName("on_sale_double")
    public TabPreloadConfig onSaleDouble;

    @SerializedName("on_sale_single")
    public TabPreloadConfig onSaleSingle;

    @SerializedName(UGCMonitor.TYPE_PHOTO)
    public TabPreloadConfig photo;

    @SerializedName("photo_header")
    public TabPreloadConfig photoHeader;

    @SerializedName("photo_single")
    public TabPreloadConfig photoSingle;

    public final TabPreloadConfig getContentDouble() {
        return this.contentDouble;
    }

    public final TabPreloadConfig getEcomLive() {
        return this.ecomLive;
    }

    public final TabPreloadConfig getGoodsDouble() {
        return this.goodsDouble;
    }

    public final TabPreloadConfig getGoodsSingle() {
        return this.goodsSingle;
    }

    public final TabPreloadConfig getOnSaleDouble() {
        return this.onSaleDouble;
    }

    public final TabPreloadConfig getOnSaleSingle() {
        return this.onSaleSingle;
    }

    public final TabPreloadConfig getPhoto() {
        return this.photo;
    }

    public final TabPreloadConfig getPhotoHeader() {
        return this.photoHeader;
    }

    public final TabPreloadConfig getPhotoSingle() {
        return this.photoSingle;
    }

    public final void setContentDouble(TabPreloadConfig tabPreloadConfig) {
        this.contentDouble = tabPreloadConfig;
    }

    public final void setEcomLive(TabPreloadConfig tabPreloadConfig) {
        this.ecomLive = tabPreloadConfig;
    }

    public final void setGoodsDouble(TabPreloadConfig tabPreloadConfig) {
        this.goodsDouble = tabPreloadConfig;
    }

    public final void setGoodsSingle(TabPreloadConfig tabPreloadConfig) {
        this.goodsSingle = tabPreloadConfig;
    }

    public final void setOnSaleDouble(TabPreloadConfig tabPreloadConfig) {
        this.onSaleDouble = tabPreloadConfig;
    }

    public final void setOnSaleSingle(TabPreloadConfig tabPreloadConfig) {
        this.onSaleSingle = tabPreloadConfig;
    }

    public final void setPhoto(TabPreloadConfig tabPreloadConfig) {
        this.photo = tabPreloadConfig;
    }

    public final void setPhotoHeader(TabPreloadConfig tabPreloadConfig) {
        this.photoHeader = tabPreloadConfig;
    }

    public final void setPhotoSingle(TabPreloadConfig tabPreloadConfig) {
        this.photoSingle = tabPreloadConfig;
    }
}
