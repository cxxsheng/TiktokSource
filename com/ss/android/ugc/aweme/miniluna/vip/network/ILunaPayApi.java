package com.ss.android.ugc.aweme.miniluna.vip.network;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.OrderInfoResponse;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.OrderInfoResponseV2;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.OrderStatusResponse;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.ValidateResponse;
import io.reactivex.Observable;

/* loaded from: classes42.dex */
public interface ILunaPayApi {
    @FormUrlEncoded
    @POST("/luna/commerce/offers/purchase")
    Observable<OrderInfoResponse> createOrder(@Field("offer_id") String str, @Field("payment_method") int i, @Field("item_id") String str2, @Field("item_type") Integer num, @Field("quantity") Integer num2);

    @FormUrlEncoded
    @POST("/luna/commerce/v2/purchase")
    Observable<OrderInfoResponseV2> createOrderV2(@Field("offer_snapshot_id") String str, @Field(Scene.SCENE_SERVICE) String str2, @Field("pay_params") String str3);

    @FormUrlEncoded
    @POST("/luna/commerce/offers/validate")
    Observable<OrderStatusResponse> queryOrderStatus(@Field("order_id") String str, @Field("payment_method") int i, @Field("is_external_success") boolean z, @Field("external_error_info") String str2);

    @FormUrlEncoded
    @POST("/luna/commerce/v2/validate")
    Observable<ValidateResponse> queryOrderStatusV2(@Field("order_id") String str);
}
