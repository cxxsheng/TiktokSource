package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class InStoreCoupon implements Serializable {

    @SerializedName("benefit_entity_id")
    public final String benefitEntityId;

    @SerializedName("coupon_tag")
    public final String couponTag;

    @SerializedName("coupon_type")
    public final Integer couponType;

    @SerializedName("coupon_id")
    public final Long coupon_id;

    @SerializedName("price_subtitle")
    public final String price_subtitle;

    @SerializedName("price_title")
    public final String price_title;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final InStoreCoupon copy(String str, String str2, String str3, String str4, Long l, String str5, Integer num, String str6) {
        return new InStoreCoupon(str, str2, str3, str4, l, str5, num, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InStoreCoupon)) {
            return false;
        }
        InStoreCoupon inStoreCoupon = (InStoreCoupon) obj;
        return Intrinsics.areEqual(this.title, inStoreCoupon.title) && Intrinsics.areEqual(this.subtitle, inStoreCoupon.subtitle) && Intrinsics.areEqual(this.price_title, inStoreCoupon.price_title) && Intrinsics.areEqual(this.price_subtitle, inStoreCoupon.price_subtitle) && Intrinsics.areEqual(this.coupon_id, inStoreCoupon.coupon_id) && Intrinsics.areEqual(this.benefitEntityId, inStoreCoupon.benefitEntityId) && Intrinsics.areEqual(this.couponType, inStoreCoupon.couponType) && Intrinsics.areEqual(this.couponTag, inStoreCoupon.couponTag);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.price_title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.price_subtitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.coupon_id;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.benefitEntityId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.couponType;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.couponTag;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InStoreCoupon(title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", price_title=");
        sb.append(this.price_title);
        sb.append(", price_subtitle=");
        sb.append(this.price_subtitle);
        sb.append(", coupon_id=");
        sb.append(this.coupon_id);
        sb.append(", benefitEntityId=");
        sb.append(this.benefitEntityId);
        sb.append(", couponType=");
        sb.append(this.couponType);
        sb.append(", couponTag=");
        sb.append(this.couponTag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBenefitEntityId() {
        return this.benefitEntityId;
    }

    public final String getCouponTag() {
        return this.couponTag;
    }

    public final Integer getCouponType() {
        return this.couponType;
    }

    public final Long getCoupon_id() {
        return this.coupon_id;
    }

    public final String getPrice_subtitle() {
        return this.price_subtitle;
    }

    public final String getPrice_title() {
        return this.price_title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public InStoreCoupon() {
        this(null, null, null, null, null, null, null, null);
    }

    public InStoreCoupon(String str, String str2, String str3, String str4, Long l, String str5, Integer num, String str6) {
        this.title = str;
        this.subtitle = str2;
        this.price_title = str3;
        this.price_subtitle = str4;
        this.coupon_id = l;
        this.benefitEntityId = str5;
        this.couponType = num;
        this.couponTag = str6;
    }
}
