package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class UserCouponGetResponse extends BaseResponse {

    @SerializedName("coupon_page")
    public final InStoreCouponPage a;

    @SerializedName("direct_get")
    public final boolean b;

    @SerializedName("show_toast")
    public final Integer c;

    @SerializedName("toast_text")
    public final String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserCouponGetResponse)) {
            return false;
        }
        UserCouponGetResponse userCouponGetResponse = (UserCouponGetResponse) obj;
        return Intrinsics.areEqual(this.a, userCouponGetResponse.a) && this.b == userCouponGetResponse.b && Intrinsics.areEqual(this.c, userCouponGetResponse.c) && Intrinsics.areEqual(this.d, userCouponGetResponse.d);
    }

    public final int hashCode() {
        InStoreCouponPage inStoreCouponPage = this.a;
        int iHashCode = (((inStoreCouponPage == null ? 0 : inStoreCouponPage.hashCode()) * 31) + (this.b ? 1231 : 1237)) * 31;
        Integer num = this.c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserCouponGetResponse(coupon_page=");
        sb.append(this.a);
        sb.append(", direct_get=");
        sb.append(this.b);
        sb.append(", show_toast=");
        sb.append(this.c);
        sb.append(", toast_text=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InStoreCouponPage LJJLIIIJLJLI() {
        return this.a;
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final Integer LJJLIIJ() {
        return this.c;
    }

    public final String LJJLJ() {
        return this.d;
    }

    public UserCouponGetResponse() {
        this(null, false, Integer.valueOf(ToastType.OLD.ordinal()), "");
    }

    public UserCouponGetResponse(InStoreCouponPage inStoreCouponPage, boolean z, Integer num, String str) {
        this.a = inStoreCouponPage;
        this.b = z;
        this.c = num;
        this.d = str;
    }
}
