package com.ss.android.ugc.aweme.discover.model.commodity.coupon;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CouponIcon implements Serializable {

    @SerializedName("height")
    public final Integer height;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("width")
    public final Integer width;

    public final CouponIcon copy(Integer num, String str, Integer num2) {
        return new CouponIcon(num, str, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponIcon)) {
            return false;
        }
        CouponIcon couponIcon = (CouponIcon) obj;
        return Intrinsics.areEqual(this.height, couponIcon.height) && Intrinsics.areEqual(this.icon, couponIcon.icon) && Intrinsics.areEqual(this.width, couponIcon.width);
    }

    public int hashCode() {
        Integer num = this.height;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.icon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.width;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponIcon(height=");
        sb.append(this.height);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public CouponIcon() {
        this(null, null, null);
    }

    public CouponIcon(Integer num, String str, Integer num2) {
        this.height = num;
        this.icon = str;
        this.width = num2;
    }
}
