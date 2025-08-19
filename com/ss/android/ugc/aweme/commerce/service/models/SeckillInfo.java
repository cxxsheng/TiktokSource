package com.ss.android.ugc.aweme.commerce.service.models;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SeckillInfo implements Serializable {

    @SerializedName("begin_time")
    public long beginTime;

    @SerializedName("current_time")
    public long currentTime;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("left_stock")
    public long leftStock;

    @SerializedName("pre_begin_time")
    public long preBeginTime;

    @SerializedName("sku_max_price")
    public int skuMaxPrice;

    @SerializedName("sku_min_price")
    public int skuMinPrice;

    @SerializedName("stock")
    public long stock;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("card_title")
    public String cardTitle = "";

    public final long getBeginTime() {
        return this.beginTime;
    }

    public final String getCardTitle() {
        return this.cardTitle;
    }

    public final long getCurrentTime() {
        return this.currentTime;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getLeftStock() {
        return this.leftStock;
    }

    public final long getPreBeginTime() {
        return this.preBeginTime;
    }

    public final int getSkuMaxPrice() {
        return this.skuMaxPrice;
    }

    public final int getSkuMinPrice() {
        return this.skuMinPrice;
    }

    public final long getStock() {
        return this.stock;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setBeginTime(long j) {
        this.beginTime = j;
    }

    public final void setCardTitle(String str) {
        this.cardTitle = str;
    }

    public final void setCurrentTime(long j) {
        this.currentTime = j;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setLeftStock(long j) {
        this.leftStock = j;
    }

    public final void setPreBeginTime(long j) {
        this.preBeginTime = j;
    }

    public final void setSkuMaxPrice(int i) {
        this.skuMaxPrice = i;
    }

    public final void setSkuMinPrice(int i) {
        this.skuMinPrice = i;
    }

    public final void setStock(long j) {
        this.stock = j;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
