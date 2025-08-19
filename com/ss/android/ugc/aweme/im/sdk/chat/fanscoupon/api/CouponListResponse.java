package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponDetail;
import java.util.List;

/* loaded from: classes44.dex */
public final class CouponListResponse extends BaseResponse {

    @SerializedName("unread_coupon_count")
    public Integer a;

    @SerializedName("coupon_unread_list")
    public List<CouponDetail> b;

    @SerializedName("history_coupon_count")
    public Integer c;

    @SerializedName("coupon_history_list")
    public List<CouponDetail> d;

    @SerializedName("has_more")
    public Boolean e;

    @SerializedName("next_cursor")
    public Long f;

    public final List<CouponDetail> LJJLIIIJLJLI() {
        return this.d;
    }

    public final List<CouponDetail> LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final Boolean getHasMore() {
        return this.e;
    }

    public final Long getNextCursor() {
        return this.f;
    }
}
