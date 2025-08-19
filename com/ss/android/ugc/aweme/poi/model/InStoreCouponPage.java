package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class InStoreCouponPage implements Serializable {

    @SerializedName("accept")
    public final InStoreButton accept;

    @SerializedName("coupon")
    public final InStoreCoupon coupon;

    @SerializedName("coupon_list")
    public final List<InStoreCoupon> couponList;

    @SerializedName("decline")
    public final InStoreButton decline;

    @SerializedName("merchant_user_info")
    public final InStoreCouponMerchantUserInfo merchant_user_info;

    @SerializedName("pop_view_schema")
    public final String popViewSchema;

    @SerializedName("schema")
    public final String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final InStoreCouponPage copy(String str, InStoreCouponMerchantUserInfo inStoreCouponMerchantUserInfo, InStoreCoupon inStoreCoupon, InStoreButton inStoreButton, InStoreButton inStoreButton2, String str2, List<InStoreCoupon> list, String str3) {
        return new InStoreCouponPage(str, inStoreCouponMerchantUserInfo, inStoreCoupon, inStoreButton, inStoreButton2, str2, list, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InStoreCouponPage)) {
            return false;
        }
        InStoreCouponPage inStoreCouponPage = (InStoreCouponPage) obj;
        return Intrinsics.areEqual(this.title, inStoreCouponPage.title) && Intrinsics.areEqual(this.merchant_user_info, inStoreCouponPage.merchant_user_info) && Intrinsics.areEqual(this.coupon, inStoreCouponPage.coupon) && Intrinsics.areEqual(this.accept, inStoreCouponPage.accept) && Intrinsics.areEqual(this.decline, inStoreCouponPage.decline) && Intrinsics.areEqual(this.schema, inStoreCouponPage.schema) && Intrinsics.areEqual(this.couponList, inStoreCouponPage.couponList) && Intrinsics.areEqual(this.popViewSchema, inStoreCouponPage.popViewSchema);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        InStoreCouponMerchantUserInfo inStoreCouponMerchantUserInfo = this.merchant_user_info;
        int iHashCode2 = (iHashCode + (inStoreCouponMerchantUserInfo == null ? 0 : inStoreCouponMerchantUserInfo.hashCode())) * 31;
        InStoreCoupon inStoreCoupon = this.coupon;
        int iHashCode3 = (iHashCode2 + (inStoreCoupon == null ? 0 : inStoreCoupon.hashCode())) * 31;
        InStoreButton inStoreButton = this.accept;
        int iHashCode4 = (iHashCode3 + (inStoreButton == null ? 0 : inStoreButton.hashCode())) * 31;
        InStoreButton inStoreButton2 = this.decline;
        int iHashCode5 = (iHashCode4 + (inStoreButton2 == null ? 0 : inStoreButton2.hashCode())) * 31;
        String str2 = this.schema;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<InStoreCoupon> list = this.couponList;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.popViewSchema;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InStoreCouponPage(title=");
        sb.append(this.title);
        sb.append(", merchant_user_info=");
        sb.append(this.merchant_user_info);
        sb.append(", coupon=");
        sb.append(this.coupon);
        sb.append(", accept=");
        sb.append(this.accept);
        sb.append(", decline=");
        sb.append(this.decline);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", couponList=");
        sb.append(this.couponList);
        sb.append(", popViewSchema=");
        sb.append(this.popViewSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InStoreButton getAccept() {
        return this.accept;
    }

    public final InStoreCoupon getCoupon() {
        return this.coupon;
    }

    public final List<InStoreCoupon> getCouponList() {
        return this.couponList;
    }

    public final InStoreButton getDecline() {
        return this.decline;
    }

    public final InStoreCouponMerchantUserInfo getMerchant_user_info() {
        return this.merchant_user_info;
    }

    public final String getPopViewSchema() {
        return this.popViewSchema;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public InStoreCouponPage() {
        this(null, null, null, null, null, null, null, null);
    }

    public InStoreCouponPage(String str, InStoreCouponMerchantUserInfo inStoreCouponMerchantUserInfo, InStoreCoupon inStoreCoupon, InStoreButton inStoreButton, InStoreButton inStoreButton2, String str2, List<InStoreCoupon> list, String str3) {
        this.title = str;
        this.merchant_user_info = inStoreCouponMerchantUserInfo;
        this.coupon = inStoreCoupon;
        this.accept = inStoreButton;
        this.decline = inStoreButton2;
        this.schema = str2;
        this.couponList = list;
        this.popViewSchema = str3;
    }
}
