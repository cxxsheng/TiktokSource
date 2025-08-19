package com.ss.android.ugc.aweme.lvideo.theater.coupon;

import X.C21423318lw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CouponResponse extends BaseResponse {

    @SerializedName("success")
    public final Boolean a;

    @SerializedName("show_type")
    public final Integer b;

    @SerializedName("fail_code")
    public final Integer c;

    @SerializedName("pop_up")
    public final C21423318lw d;

    @SerializedName("toast")
    public final String e;

    @SerializedName("coupon_meta_no")
    public final String f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponResponse)) {
            return false;
        }
        CouponResponse couponResponse = (CouponResponse) obj;
        return Intrinsics.areEqual(this.a, couponResponse.a) && Intrinsics.areEqual(this.b, couponResponse.b) && Intrinsics.areEqual(this.c, couponResponse.c) && Intrinsics.areEqual(this.d, couponResponse.d) && Intrinsics.areEqual(this.e, couponResponse.e) && Intrinsics.areEqual(this.f, couponResponse.f);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        C21423318lw c21423318lw = this.d;
        int iHashCode4 = (iHashCode3 + (c21423318lw == null ? 0 : c21423318lw.hashCode())) * 31;
        String str = this.e;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponResponse(success=");
        sb.append(this.a);
        sb.append(", showType=");
        sb.append(this.b);
        sb.append(", failCode=");
        sb.append(this.c);
        sb.append(", popup=");
        sb.append(this.d);
        sb.append(", toast=");
        sb.append(this.e);
        sb.append(", couponMetaNo=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.f;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final C21423318lw LJJLIIJ() {
        return this.d;
    }

    public final Integer LJJLJ() {
        return this.b;
    }

    public final Boolean LJJLJLI() {
        return this.a;
    }

    public final String getToast() {
        return this.e;
    }

    public CouponResponse() {
        this(null, null, null, null, null, null);
    }

    public CouponResponse(Boolean bool, Integer num, Integer num2, C21423318lw c21423318lw, String str, String str2) {
        this.a = bool;
        this.b = num;
        this.c = num2;
        this.d = c21423318lw;
        this.e = str;
        this.f = str2;
    }
}
