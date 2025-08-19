package com.ss.android.ugc.aweme.discover.model.commodity.coupon;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CouponText implements Serializable {

    @SerializedName("is_bold")
    public final Boolean isBold;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    public final CouponText copy(Boolean bool, String str, String str2) {
        return new CouponText(bool, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponText)) {
            return false;
        }
        CouponText couponText = (CouponText) obj;
        return Intrinsics.areEqual(this.isBold, couponText.isBold) && Intrinsics.areEqual(this.text, couponText.text) && Intrinsics.areEqual(this.textColor, couponText.textColor);
    }

    public int hashCode() {
        Boolean bool = this.isBold;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textColor;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponText(isBold=");
        sb.append(this.isBold);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Boolean isBold() {
        return this.isBold;
    }

    public CouponText() {
        this(null, null, null);
    }

    public CouponText(Boolean bool, String str, String str2) {
        this.isBold = bool;
        this.text = str;
        this.textColor = str2;
    }
}
