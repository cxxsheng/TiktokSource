package com.bytedance.android.shopping.buynow.data.remote;

import X.C350130DhI;
import X.C350710DiE;
import X.C353870DnK;
import X.C353900DnN;
import X.C354090Dng;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface BuyNowApi {
    public static final C350710DiE LIZ = C350710DiE.LIZ;

    @POST("/order/yata/createOrder")
    Observable<SsResponse<C353870DnK>> createOrder(@Body C354090Dng c354090Dng, @Query("b_type_new") int i, @Query("sub_b_type") int i2, @Query("buy_render_shape") Integer num, @Query("webcast_appid") String str);

    @POST("/order/yata/confirmOrderRender")
    Observable<SsResponse<String>> getQuery(@Body C350130DhI c350130DhI, @Query("b_type_new") int i, @Query("sub_b_type") int i2, @Query("buy_render_shape") Integer num, @Query("webcast_appid") String str);

    @FormUrlEncoded
    @POST
    Observable<SsResponse<C353900DnN>> queryPayStatus(@Url String str, @Field("json_form") JSONObject jSONObject, @Query("b_type_new") int i, @Query("sub_b_type") int i2, @Query("webcast_appid") String str2);
}
