package com.ss.android.ugc.aweme.lvideo.theater.coupon;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;

/* loaded from: classes45.dex */
public interface CouponApi {
    @FormUrlEncoded
    @POST("/aweme/v1/long/video/send_coupon")
    Call<CouponResponse> sendCouponRequest(@Field("token") String str, @Field(Scene.SCENE_SERVICE) String str2);
}
