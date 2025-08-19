package com.ss.android.ugc.aweme.commercialize.coupon.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class WalletCouponInfo {

    @SerializedName("bg_url")
    public UrlModel bgUrl;

    @SerializedName("code")
    public String couponCode;

    @SerializedName("coupon_code")
    public String couponId;

    @SerializedName("coupon_template_id")
    public int couponTemplateId;

    @SerializedName("coupon_type")
    public int couponType;

    @SerializedName("coupon_detail_url")
    public String detailUrl;

    @SerializedName("grant_seconds")
    public String grantTime;

    @SerializedName("hint_text")
    public String hintText;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName("is_default_head_image")
    public boolean isDefaultHeadImage;

    @SerializedName("is_near_expire")
    public boolean isExpired;

    @SerializedName("merchant_user_id")
    public long merchantId;

    @SerializedName("merchant_name")
    public String merchantName;

    @SerializedName("source")
    public int source;

    @SerializedName("status")
    public int status;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("valid_text")
    public String validText;

    @SerializedName("valid_end")
    public String validTimeEnd;

    @SerializedName("valid_start")
    public String validTimeStart;

    public final WalletCouponInfo copy(int i, String str, int i2, String str2, String str3, UrlModel urlModel, UrlModel urlModel2, long j, String str4, String str5, String str6, String str7, String str8, int i3, int i4, boolean z, boolean z2, String str9, String str10) {
        return new WalletCouponInfo(i, str, i2, str2, str3, urlModel, urlModel2, j, str4, str5, str6, str7, str8, i3, i4, z, z2, str9, str10);
    }

    public String toString() {
        return "WalletCouponInfo(couponTemplateId=" + this.couponTemplateId + ", couponId=" + this.couponId + ", couponType=" + this.couponType + ", couponCode=" + this.couponCode + ", title=" + this.title + ", bgUrl=" + this.bgUrl + ", iconUrl=" + this.iconUrl + ", merchantId=" + this.merchantId + ", merchantName=" + this.merchantName + ", validTimeStart=" + this.validTimeStart + ", validTimeEnd=" + this.validTimeEnd + ", validText=" + this.validText + ", grantTime=" + this.grantTime + ", status=" + this.status + ", source=" + this.source + ", isExpired=" + this.isExpired + ", isDefaultHeadImage=" + this.isDefaultHeadImage + ", hintText=" + this.hintText + ", detailUrl=" + this.detailUrl + ')';
    }

    public final UrlModel getBgUrl() {
        return this.bgUrl;
    }

    public final String getCouponCode() {
        return this.couponCode;
    }

    public final String getCouponId() {
        return this.couponId;
    }

    public final int getCouponTemplateId() {
        return this.couponTemplateId;
    }

    public final int getCouponType() {
        return this.couponType;
    }

    public final String getDetailUrl() {
        return this.detailUrl;
    }

    public final String getGrantTime() {
        return this.grantTime;
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final long getMerchantId() {
        return this.merchantId;
    }

    public final String getMerchantName() {
        return this.merchantName;
    }

    public final int getSource() {
        return this.source;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getValidText() {
        return this.validText;
    }

    public final String getValidTimeEnd() {
        return this.validTimeEnd;
    }

    public final String getValidTimeStart() {
        return this.validTimeStart;
    }

    public final boolean isDefaultHeadImage() {
        return this.isDefaultHeadImage;
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    public int hashCode() {
        int iHashCode;
        String str = this.couponId;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        long j = this.merchantId;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public WalletCouponInfo() {
        this(0, "", 0, "", "", new UrlModel(), new UrlModel(), 0L, "", "", "", "", "", 0, 0, false, false, "", "");
    }

    public final void setBgUrl(UrlModel urlModel) {
        this.bgUrl = urlModel;
    }

    public final void setCouponCode(String str) {
        this.couponCode = str;
    }

    public final void setCouponId(String str) {
        this.couponId = str;
    }

    public final void setCouponTemplateId(int i) {
        this.couponTemplateId = i;
    }

    public final void setCouponType(int i) {
        this.couponType = i;
    }

    public final void setDefaultHeadImage(boolean z) {
        this.isDefaultHeadImage = z;
    }

    public final void setDetailUrl(String str) {
        this.detailUrl = str;
    }

    public final void setExpired(boolean z) {
        this.isExpired = z;
    }

    public final void setGrantTime(String str) {
        this.grantTime = str;
    }

    public final void setHintText(String str) {
        this.hintText = str;
    }

    public final void setIconUrl(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public final void setMerchantId(long j) {
        this.merchantId = j;
    }

    public final void setMerchantName(String str) {
        this.merchantName = str;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setValidText(String str) {
        this.validText = str;
    }

    public final void setValidTimeEnd(String str) {
        this.validTimeEnd = str;
    }

    public final void setValidTimeStart(String str) {
        this.validTimeStart = str;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(WalletCouponInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.coupon.model.WalletCouponInfo");
        WalletCouponInfo walletCouponInfo = (WalletCouponInfo) obj;
        if (Intrinsics.areEqual(this.couponId, walletCouponInfo.couponId) && this.merchantId == walletCouponInfo.merchantId) {
            return true;
        }
        return false;
    }

    public WalletCouponInfo(int i, String str, int i2, String str2, String str3, UrlModel urlModel, UrlModel urlModel2, long j, String str4, String str5, String str6, String str7, String str8, int i3, int i4, boolean z, boolean z2, String str9, String str10) {
        this.couponTemplateId = i;
        this.couponId = str;
        this.couponType = i2;
        this.couponCode = str2;
        this.title = str3;
        this.bgUrl = urlModel;
        this.iconUrl = urlModel2;
        this.merchantId = j;
        this.merchantName = str4;
        this.validTimeStart = str5;
        this.validTimeEnd = str6;
        this.validText = str7;
        this.grantTime = str8;
        this.status = i3;
        this.source = i4;
        this.isExpired = z;
        this.isDefaultHeadImage = z2;
        this.hintText = str9;
        this.detailUrl = str10;
    }
}
