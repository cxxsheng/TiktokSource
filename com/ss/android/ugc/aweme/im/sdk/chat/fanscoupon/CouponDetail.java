package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon;

import X.C2239191Cdm;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class CouponDetail implements Serializable {
    public static final C2239191Cdm Companion = new Object() { // from class: X.1Cdm
    };

    @SerializedName("coupon_status")
    public int couponStatus;

    @SerializedName("coupon_type")
    public int couponType;

    @SerializedName("credit")
    public int credit;

    @SerializedName("discount")
    public float discount;

    @SerializedName("expire_time")
    public long expireTime;

    @SerializedName("left_count")
    public long leftCount;

    @SerializedName("product_detail")
    public ProductDetail productDetail;

    @SerializedName("server_message_id")
    public long serverMessageId;

    @SerializedName("shop_detail")
    public ShopDetail shopDetail;

    @SerializedName("show_expire_time")
    public String showExpireTime;

    @SerializedName("threshold")
    public long threshold;

    @SerializedName("coupon_meta_id")
    public String couponMetaId = "";

    @SerializedName("type_string")
    public String typeString = "";

    @SerializedName("url")
    public String url = "";

    @SerializedName("coupon_name")
    public String couponName = "";
    public int showType = 1;

    public final String getCouponMetaId() {
        return this.couponMetaId;
    }

    public final String getCouponName() {
        return this.couponName;
    }

    public final int getCouponStatus() {
        return this.couponStatus;
    }

    public final int getCouponType() {
        return this.couponType;
    }

    public final int getCredit() {
        return this.credit;
    }

    public final float getDiscount() {
        return this.discount;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final long getLeftCount() {
        return this.leftCount;
    }

    public final ProductDetail getProductDetail() {
        return this.productDetail;
    }

    public final long getServerMessageId() {
        return this.serverMessageId;
    }

    public final ShopDetail getShopDetail() {
        return this.shopDetail;
    }

    public final String getShowExpireTime() {
        return this.showExpireTime;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final long getThreshold() {
        return this.threshold;
    }

    public final String getTypeString() {
        return this.typeString;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setCouponMetaId(String str) {
        this.couponMetaId = str;
    }

    public final void setCouponName(String str) {
        this.couponName = str;
    }

    public final void setCouponStatus(int i) {
        this.couponStatus = i;
    }

    public final void setCouponType(int i) {
        this.couponType = i;
    }

    public final void setCredit(int i) {
        this.credit = i;
    }

    public final void setDiscount(float f) {
        this.discount = f;
    }

    public final void setExpireTime(long j) {
        this.expireTime = j;
    }

    public final void setLeftCount(long j) {
        this.leftCount = j;
    }

    public final void setProductDetail(ProductDetail productDetail) {
        this.productDetail = productDetail;
    }

    public final void setServerMessageId(long j) {
        this.serverMessageId = j;
    }

    public final void setShopDetail(ShopDetail shopDetail) {
        this.shopDetail = shopDetail;
    }

    public final void setShowExpireTime(String str) {
        this.showExpireTime = str;
    }

    public final void setShowType(int i) {
        this.showType = i;
    }

    public final void setThreshold(long j) {
        this.threshold = j;
    }

    public final void setTypeString(String str) {
        this.typeString = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
