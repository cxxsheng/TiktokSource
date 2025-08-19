package com.ss.android.ugc.aweme.live.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class GroupPurchaseFlashSale implements Serializable {

    @SerializedName("flash_sale_id")
    public String flashSaleId;

    @SerializedName("flash_sale_price")
    public long flashSalePrice;

    @SerializedName("init_quantity")
    public long initQuantity;

    @SerializedName("left_quantity")
    public long leftQuantity;

    @SerializedName("need_warm_up")
    public boolean needWarmUp;

    @SerializedName("quantity_percentage")
    public float quantityPercentage;

    @SerializedName("warn_up_seconds")
    public int warnUpSeconds;

    @SerializedName("end_time")
    public String endTime = "0";

    @SerializedName("start_time")
    public String startTime = "0";

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getFlashSaleId() {
        return this.flashSaleId;
    }

    public final long getFlashSalePrice() {
        return this.flashSalePrice;
    }

    public final long getInitQuantity() {
        return this.initQuantity;
    }

    public final long getLeftQuantity() {
        return this.leftQuantity;
    }

    public final boolean getNeedWarmUp() {
        return this.needWarmUp;
    }

    public final float getQuantityPercentage() {
        return this.quantityPercentage;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final int getWarnUpSeconds() {
        return this.warnUpSeconds;
    }

    public final void setEndTime(String str) {
        this.endTime = str;
    }

    public final void setFlashSaleId(String str) {
        this.flashSaleId = str;
    }

    public final void setFlashSalePrice(long j) {
        this.flashSalePrice = j;
    }

    public final void setInitQuantity(long j) {
        this.initQuantity = j;
    }

    public final void setLeftQuantity(long j) {
        this.leftQuantity = j;
    }

    public final void setNeedWarmUp(boolean z) {
        this.needWarmUp = z;
    }

    public final void setQuantityPercentage(float f) {
        this.quantityPercentage = f;
    }

    public final void setStartTime(String str) {
        this.startTime = str;
    }

    public final void setWarnUpSeconds(int i) {
        this.warnUpSeconds = i;
    }
}
