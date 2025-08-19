package com.ss.android.ugc.aweme.commerce.service.models;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TaobaoCouponInfo implements Serializable {

    @SerializedName("coupon_amount")
    public String couponAmount;

    @SerializedName("coupon_open_url")
    public String couponOpenUrl;

    @SerializedName("coupon_web_url")
    public String couponWebUrl;

    public final TaobaoCouponInfo copy(String str, String str2, String str3) {
        return new TaobaoCouponInfo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaobaoCouponInfo)) {
            return false;
        }
        TaobaoCouponInfo taobaoCouponInfo = (TaobaoCouponInfo) obj;
        return Intrinsics.areEqual(this.couponAmount, taobaoCouponInfo.couponAmount) && Intrinsics.areEqual(this.couponWebUrl, taobaoCouponInfo.couponWebUrl) && Intrinsics.areEqual(this.couponOpenUrl, taobaoCouponInfo.couponOpenUrl);
    }

    public int hashCode() {
        String str = this.couponAmount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.couponWebUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.couponOpenUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaobaoCouponInfo(couponAmount=");
        sb.append(this.couponAmount);
        sb.append(", couponWebUrl=");
        sb.append(this.couponWebUrl);
        sb.append(", couponOpenUrl=");
        sb.append(this.couponOpenUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCouponAmount() {
        return this.couponAmount;
    }

    public final String getCouponOpenUrl() {
        return this.couponOpenUrl;
    }

    public final String getCouponWebUrl() {
        return this.couponWebUrl;
    }

    public TaobaoCouponInfo() {
        this("", "", "");
    }

    public final void setCouponAmount(String str) {
        this.couponAmount = str;
    }

    public final void setCouponOpenUrl(String str) {
        this.couponOpenUrl = str;
    }

    public final void setCouponWebUrl(String str) {
        this.couponWebUrl = str;
    }

    public TaobaoCouponInfo(String str, String str2, String str3) {
        this.couponAmount = str;
        this.couponWebUrl = str2;
        this.couponOpenUrl = str3;
    }
}
