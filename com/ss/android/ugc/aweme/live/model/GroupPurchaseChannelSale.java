package com.ss.android.ugc.aweme.live.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class GroupPurchaseChannelSale implements Serializable {

    @SerializedName("coupon_id")
    public String couponId;

    @SerializedName("coupon_name")
    public String couponName;

    @SerializedName("coupon_text")
    public String couponText;

    @SerializedName("coupon_type")
    public String couponType;

    @SerializedName("end_time")
    public Long endTime;

    @SerializedName("init_quantity")
    public Long initQuantity;

    @SerializedName("left_quantity")
    public Long leftQuantity;

    @SerializedName("post_price")
    public Integer postPrice;

    @SerializedName("start_time")
    public Long startTime;

    public final String getCouponId() {
        return this.couponId;
    }

    public final String getCouponName() {
        return this.couponName;
    }

    public final String getCouponText() {
        return this.couponText;
    }

    public final String getCouponType() {
        return this.couponType;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getInitQuantity() {
        return this.initQuantity;
    }

    public final Long getLeftQuantity() {
        return this.leftQuantity;
    }

    public final Integer getPostPrice() {
        return this.postPrice;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final void setCouponId(String str) {
        this.couponId = str;
    }

    public final void setCouponName(String str) {
        this.couponName = str;
    }

    public final void setCouponText(String str) {
        this.couponText = str;
    }

    public final void setCouponType(String str) {
        this.couponType = str;
    }

    public final void setEndTime(Long l) {
        this.endTime = l;
    }

    public final void setInitQuantity(Long l) {
        this.initQuantity = l;
    }

    public final void setLeftQuantity(Long l) {
        this.leftQuantity = l;
    }

    public final void setPostPrice(Integer num) {
        this.postPrice = num;
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }
}
