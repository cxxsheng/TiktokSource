package com.bytedance.android.shopping.inflow.common.data.api;

import X.C342050DMi;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Single;

/* loaded from: classes53.dex */
public interface ApplyCouponApi {
    public static final C342050DMi LIZ = C342050DMi.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v2/commerce/coupon/apply")
    Single<ApplyCouponResponse> applyCoupon(@Field("coupon_meta_id") String str);
}
