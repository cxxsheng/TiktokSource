package com.bytedance.locallife.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyTabPinTopConfig$CouponInfo {

    @SerializedName("amount")
    public final Integer amount;

    @SerializedName("bar_amount")
    public final Integer barAmount;

    @SerializedName("coupon_desc")
    public final String couponDesc;

    @SerializedName("coupon_id")
    public final String couponId;

    @SerializedName("coupon_type")
    public final String couponType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String tittle;

    @SerializedName("trans_coupon_data")
    public final String transCouponData;

    public final NearbyTabPinTopConfig$CouponInfo copy(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2) {
        return new NearbyTabPinTopConfig$CouponInfo(num, str, str2, str3, str4, str5, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyTabPinTopConfig$CouponInfo)) {
            return false;
        }
        NearbyTabPinTopConfig$CouponInfo nearbyTabPinTopConfig$CouponInfo = (NearbyTabPinTopConfig$CouponInfo) obj;
        return Intrinsics.areEqual(this.amount, nearbyTabPinTopConfig$CouponInfo.amount) && Intrinsics.areEqual(this.couponDesc, nearbyTabPinTopConfig$CouponInfo.couponDesc) && Intrinsics.areEqual(this.transCouponData, nearbyTabPinTopConfig$CouponInfo.transCouponData) && Intrinsics.areEqual(this.tittle, nearbyTabPinTopConfig$CouponInfo.tittle) && Intrinsics.areEqual(this.couponId, nearbyTabPinTopConfig$CouponInfo.couponId) && Intrinsics.areEqual(this.couponType, nearbyTabPinTopConfig$CouponInfo.couponType) && Intrinsics.areEqual(this.barAmount, nearbyTabPinTopConfig$CouponInfo.barAmount);
    }

    public int hashCode() {
        Integer num = this.amount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.couponDesc;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.transCouponData;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tittle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.couponId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.couponType;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.barAmount;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponInfo(amount=");
        sb.append(this.amount);
        sb.append(", couponDesc=");
        sb.append(this.couponDesc);
        sb.append(", transCouponData=");
        sb.append(this.transCouponData);
        sb.append(", tittle=");
        sb.append(this.tittle);
        sb.append(", couponId=");
        sb.append(this.couponId);
        sb.append(", couponType=");
        sb.append(this.couponType);
        sb.append(", barAmount=");
        sb.append(this.barAmount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAmount() {
        return this.amount;
    }

    public final Integer getBarAmount() {
        return this.barAmount;
    }

    public final String getCouponDesc() {
        return this.couponDesc;
    }

    public final String getCouponId() {
        return this.couponId;
    }

    public final String getCouponType() {
        return this.couponType;
    }

    public final String getTittle() {
        return this.tittle;
    }

    public final String getTransCouponData() {
        return this.transCouponData;
    }

    public NearbyTabPinTopConfig$CouponInfo() {
        this(null, null, null, null, null, null, null);
    }

    public NearbyTabPinTopConfig$CouponInfo(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2) {
        this.amount = num;
        this.couponDesc = str;
        this.transCouponData = str2;
        this.tittle = str3;
        this.couponId = str4;
        this.couponType = str5;
        this.barAmount = num2;
    }
}
