package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api;

import X.C1836440xmR;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes31.dex */
public final class JoinGroupGiftInfoResponse extends BaseResponse {

    @SerializedName("coupon_gift_status")
    public final int a = JoinCouponGiftStatus.Invalid.getValue();

    @SerializedName("coupon_gift_list")
    public final List<C1836440xmR> b;

    public final List<C1836440xmR> LJJLIIIJLJLI() {
        return this.b;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.a;
    }
}
