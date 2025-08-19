package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class UserCouponCommitResponse extends BaseResponse {

    @SerializedName("coupon_page")
    public final InStoreCouponPage a;

    @SerializedName("follow_status")
    public final Integer b;

    @SerializedName("show_toast")
    public final Integer c;

    @SerializedName("toast_text")
    public final String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserCouponCommitResponse)) {
            return false;
        }
        UserCouponCommitResponse userCouponCommitResponse = (UserCouponCommitResponse) obj;
        return Intrinsics.areEqual(this.a, userCouponCommitResponse.a) && Intrinsics.areEqual(this.b, userCouponCommitResponse.b) && Intrinsics.areEqual(this.c, userCouponCommitResponse.c) && Intrinsics.areEqual(this.d, userCouponCommitResponse.d);
    }

    public final int hashCode() {
        InStoreCouponPage inStoreCouponPage = this.a;
        int iHashCode = (inStoreCouponPage == null ? 0 : inStoreCouponPage.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserCouponCommitResponse(coupon_page=");
        sb.append(this.a);
        sb.append(", follow_status=");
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

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final Integer LJJLIIJ() {
        return this.c;
    }

    public final String LJJLJ() {
        return this.d;
    }

    public UserCouponCommitResponse() {
        this(null, Integer.valueOf(ToastType.OLD.ordinal()), 0, "");
    }

    public UserCouponCommitResponse(InStoreCouponPage inStoreCouponPage, Integer num, Integer num2, String str) {
        this.a = inStoreCouponPage;
        this.b = num;
        this.c = num2;
        this.d = str;
    }
}
