package com.ss.android.ugc.aweme.feed.model.coupon;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CouponMeta implements Serializable {

    @SerializedName("coupon_meta_desc")
    public final String couponMetaDesc;

    @SerializedName("coupon_meta_id")
    public final Long couponMetaId;

    @SerializedName("coupon_meta_name")
    public final String couponMetaName;

    @SerializedName("coupon_sub_type")
    public final Integer couponSubType;

    @SerializedName("coupon_type")
    public final Integer couponType;

    @SerializedName("credit")
    public final Long credit;

    @SerializedName("discount")
    public final Long discount;

    @SerializedName("limit_kol_id")
    public final Long limitKolId;

    @SerializedName("shop_id")
    public final Long shopId;

    @SerializedName("status")
    public final Integer status;

    @SerializedName("threshold")
    public final Long threshold;

    @SerializedName("threshold_text")
    public final String thresholdText;

    public final CouponMeta copy(Long l, String str, String str2, Integer num, Integer num2, Long l2, Long l3, Integer num3, Long l4, Long l5, Long l6, String str3) {
        return new CouponMeta(l, str, str2, num, num2, l2, l3, num3, l4, l5, l6, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponMeta)) {
            return false;
        }
        CouponMeta couponMeta = (CouponMeta) obj;
        return Intrinsics.areEqual(this.couponMetaId, couponMeta.couponMetaId) && Intrinsics.areEqual(this.couponMetaName, couponMeta.couponMetaName) && Intrinsics.areEqual(this.couponMetaDesc, couponMeta.couponMetaDesc) && Intrinsics.areEqual(this.status, couponMeta.status) && Intrinsics.areEqual(this.couponType, couponMeta.couponType) && Intrinsics.areEqual(this.shopId, couponMeta.shopId) && Intrinsics.areEqual(this.limitKolId, couponMeta.limitKolId) && Intrinsics.areEqual(this.couponSubType, couponMeta.couponSubType) && Intrinsics.areEqual(this.discount, couponMeta.discount) && Intrinsics.areEqual(this.threshold, couponMeta.threshold) && Intrinsics.areEqual(this.credit, couponMeta.credit) && Intrinsics.areEqual(this.thresholdText, couponMeta.thresholdText);
    }

    public int hashCode() {
        Long l = this.couponMetaId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.couponMetaName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.couponMetaDesc;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.status;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.couponType;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.shopId;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.limitKolId;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num3 = this.couponSubType;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l4 = this.discount;
        int iHashCode9 = (iHashCode8 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.threshold;
        int iHashCode10 = (iHashCode9 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.credit;
        int iHashCode11 = (iHashCode10 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str3 = this.thresholdText;
        return iHashCode11 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "CouponMeta(couponMetaId=" + this.couponMetaId + ", couponMetaName=" + this.couponMetaName + ", couponMetaDesc=" + this.couponMetaDesc + ", status=" + this.status + ", couponType=" + this.couponType + ", shopId=" + this.shopId + ", limitKolId=" + this.limitKolId + ", couponSubType=" + this.couponSubType + ", discount=" + this.discount + ", threshold=" + this.threshold + ", credit=" + this.credit + ", thresholdText=" + this.thresholdText + ')';
    }

    public final String getCouponMetaDesc() {
        return this.couponMetaDesc;
    }

    public final Long getCouponMetaId() {
        return this.couponMetaId;
    }

    public final String getCouponMetaName() {
        return this.couponMetaName;
    }

    public final Integer getCouponSubType() {
        return this.couponSubType;
    }

    public final Integer getCouponType() {
        return this.couponType;
    }

    public final Long getCredit() {
        return this.credit;
    }

    public final Long getDiscount() {
        return this.discount;
    }

    public final Long getLimitKolId() {
        return this.limitKolId;
    }

    public final Long getShopId() {
        return this.shopId;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Long getThreshold() {
        return this.threshold;
    }

    public final String getThresholdText() {
        return this.thresholdText;
    }

    public CouponMeta() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public CouponMeta(Long l, String str, String str2, Integer num, Integer num2, Long l2, Long l3, Integer num3, Long l4, Long l5, Long l6, String str3) {
        this.couponMetaId = l;
        this.couponMetaName = str;
        this.couponMetaDesc = str2;
        this.status = num;
        this.couponType = num2;
        this.shopId = l2;
        this.limitKolId = l3;
        this.couponSubType = num3;
        this.discount = l4;
        this.threshold = l5;
        this.credit = l6;
        this.thresholdText = str3;
    }
}
