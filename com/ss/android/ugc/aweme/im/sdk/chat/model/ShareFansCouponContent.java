package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import X.C577110MdW;
import android.content.res.Resources;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ShareFansCouponContent extends BaseContent {

    @SerializedName("coupon_type")
    public int couponType;

    @SerializedName("credit")
    public int credit;

    @SerializedName("discount")
    public float discount;

    @SerializedName("expire_time")
    public long expireTime;
    public transient boolean needUpdateFromUseCoupon;

    @SerializedName("product_detail")
    public ProductDetail productDetail;

    @SerializedName("shop_detail")
    public ShopDetail shopDetail;

    @SerializedName("coupon_meta_id")
    public String couponMetaId = "";

    @SerializedName("show_expire_time")
    public String showExpireTime = "";

    @SerializedName("coupon_name")
    public String couponName = "";

    @SerializedName("type_string")
    public String typeString = "";

    @SerializedName("url")
    public String url = "";

    @SerializedName("threshold")
    public String threshold = "";

    public final String getCouponMetaId() {
        return this.couponMetaId;
    }

    public final String getCouponName() {
        return this.couponName;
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

    public final boolean getNeedUpdateFromUseCoupon() {
        return this.needUpdateFromUseCoupon;
    }

    public final ProductDetail getProductDetail() {
        return this.productDetail;
    }

    public final ShopDetail getShopDetail() {
        return this.shopDetail;
    }

    public final String getShowExpireTime() {
        return this.showExpireTime;
    }

    public final String getThreshold() {
        return this.threshold;
    }

    public final String getTypeString() {
        return this.typeString;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1137f4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final boolean isValidCoupon() {
        int i;
        int i2 = this.couponType;
        if (i2 != 22 && i2 != 42 && !C577110MdW.LIZIZ(i2) && (i = this.couponType) != 21 && i != 41) {
            return false;
        }
        return true;
    }

    public final void setCouponMetaId(String str) {
        this.couponMetaId = str;
    }

    public final void setCouponName(String str) {
        this.couponName = str;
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

    public final void setNeedUpdateFromUseCoupon(boolean z) {
        this.needUpdateFromUseCoupon = z;
    }

    public final void setProductDetail(ProductDetail productDetail) {
        this.productDetail = productDetail;
    }

    public final void setShopDetail(ShopDetail shopDetail) {
        this.shopDetail = shopDetail;
    }

    public final void setShowExpireTime(String str) {
        this.showExpireTime = str;
    }

    public final void setThreshold(String str) {
        this.threshold = str;
    }

    public final void setTypeString(String str) {
        this.typeString = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
