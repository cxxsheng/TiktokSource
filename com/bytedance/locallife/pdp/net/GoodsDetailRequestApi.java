package com.bytedance.locallife.pdp.net;

import X.C16QG;
import X.C16QT;
import X.C16QV;
import X.C16R1;
import X.C16RB;
import X.C1903130zW0;
import X.C1903150zW2;
import X.C1908320zeN;
import X.C408290Fsu;
import com.bytedance.locallife.pdp.entity.GoodsBizCodeInfo;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;

/* loaded from: classes38.dex */
public interface GoodsDetailRequestApi {
    public static final C1908320zeN LIZ = C1908320zeN.LIZ;

    @GET("/aweme/v2/namek/user/goods/agreement/info/")
    Single<C408290Fsu> checkConfirmAgreement();

    @POST("/aweme/v2/saiyan/coupon/activity/want/")
    Single<C16RB> collect(@Body C16R1 c16r1);

    @GET("https://local_life_service_goods_detail.addone.bytedance.net/f/getTenantAccessToken")
    Observable<SsResponse<C1903130zW0>> getDebugGoodsDetailInfo(@QueryMap Map<String, String> map);

    @GET("/aweme/v2/poi/user/trade/product/info/")
    Observable<SsResponse<C1903130zW0>> getGoodsDetailInfo(@QueryMap Map<String, String> map);

    @GET("{preReqPath}")
    Observable<SsResponse<C1903130zW0>> getGoodsDetailInfoAhead(@Path("preReqPath") String str, @QueryMap Map<String, String> map);

    @GET("{realPath}")
    Observable<SsResponse<C1903130zW0>> getGoodsDetailInfoWhenDowngrade(@Path("realPath") String str, @QueryMap Map<String, String> map);

    @GET("/aweme/v2/poi/user/trade/product/module/info")
    Observable<SsResponse<C1903130zW0>> getGoodsDetailModuleInfo(@QueryMap Map<String, String> map);

    @GET("/aweme/v1/bizcode/product")
    Observable<GoodsBizCodeInfo> getProductBizCode(@Query("product_id") String str);

    @POST("https://dypay.douyin.com/addone/alert/api/error_info/insert_one")
    Single<Object> postApiErrorToFEMonitorPlatform(@Body C16QT c16qt);

    @POST("https://dypay.douyin.com/addone/alert/api/error_info/insert_one")
    Single<Object> postEventToFEMonitorPlatform(@Body C16QV c16qv);

    @POST("/aweme/v2/poi/user/trade/product/decision/update/")
    Single<C1903150zW2> uploadHasSeenData(@Body C16QG c16qg);
}
