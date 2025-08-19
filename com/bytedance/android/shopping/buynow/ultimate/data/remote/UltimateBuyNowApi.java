package com.bytedance.android.shopping.buynow.ultimate.data.remote;

import X.C350120DhH;
import X.C350720DiF;
import X.C353870DnK;
import X.C354090Dng;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface UltimateBuyNowApi {
    public static final C350720DiF LIZ = C350720DiF.LIZ;

    @POST("/order/component/createOrder/")
    Observable<SsResponse<C353870DnK>> createOrderForUltimateBuy(@Body C354090Dng c354090Dng, @Query("b_type_new") int i, @Query("sub_b_type") int i2, @Query("buy_render_shape") Integer num, @Query("webcast_appid") String str);

    @POST("/order/component/confirmOrderPrefetch/")
    Observable<SsResponse<String>> getPrefetchForUltimateBuy(@Body C350120DhH c350120DhH, @Query("b_type_new") int i, @Query("sub_b_type") int i2, @Query("buy_render_shape") Integer num, @Query("biz_identity") String str);

    @POST("/order/component/confirmOrder/")
    Observable<SsResponse<String>> getQueryForUltimateBuy(@Body C350120DhH c350120DhH, @Query("b_type_new") int i, @Query("sub_b_type") int i2, @Query("buy_render_shape") Integer num, @Query("webcast_appid") String str);
}
