package com.ss.android.ugc.aweme.payment.repurchase.model;

import X.AnonymousClass0997;
import X.C1694410u5M;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes45.dex */
public final class ContentPayCouponApplyResponse extends BaseResponse {

    @SerializedName("apply_status")
    public int a;

    @SerializedName("apply_coupon")
    public AnonymousClass0997 b;

    @SerializedName("apply_coupons")
    public List<AnonymousClass0997> c;

    @SerializedName("show_popup_min_discount_amount_fen")
    public long d;

    @SerializedName("coupon_pop_up_conf")
    public C1694410u5M e;

    @SerializedName("currency_type_text")
    public String f;
}
