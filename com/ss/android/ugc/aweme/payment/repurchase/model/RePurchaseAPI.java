package com.ss.android.ugc.aweme.payment.repurchase.model;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.google.gson.JsonObject;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface RePurchaseAPI {
    @FormUrlEncoded
    @POST("/douyin/content_pay/coupon/apply/")
    Object applyCoupon(@Field("product_id") String str, @Field("current_episode") int i, @Field("mix_id") String str2, @Field("item_id") String str3, @Field("ent_coupon_apply_scene") Integer num, Continuation<? super ContentPayCouponApplyResponse> continuation);

    @POST("/douyin/entertainment/order/repurchase_buy_panel")
    Object getRepurchaseBuyPanel(@Body JsonObject jsonObject, Continuation<? super EntertainmentRepurchaseBuyPanelResponse> continuation);

    @POST("/douyin/entertainment/order/buy")
    Object orderBuyPanel(@Body JsonObject jsonObject, Continuation<? super EntertainmentOrderBuyResponse> continuation);
}
