package com.ss.android.ugc.aweme.trade.goods.net;

import X.C16QH;
import X.C16QU;
import X.C16QW;
import X.C16R2;
import X.C16RC;
import X.C1903140zW1;
import X.C1903170zW4;
import X.C1908580zen;
import X.C408300Fsv;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.trade.goods.entity.GoodsBizCodeInfo;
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
    public static final C1908580zen LIZ = C1908580zen.LIZ;

    @GET("/aweme/v2/namek/user/goods/agreement/info/")
    Single<C408300Fsv> checkConfirmAgreement();

    @POST("/aweme/v2/saiyan/coupon/activity/want/")
    Single<C16RC> collect(@Body C16R2 c16r2);

    @GET("https://local_life_service_goods_detail.addone.bytedance.net/f/getTenantAccessToken")
    Observable<SsResponse<C1903140zW1>> getDebugGoodsDetailInfo(@QueryMap Map<String, String> map);

    @GET("/aweme/v2/poi/user/trade/product/info/")
    Observable<SsResponse<C1903140zW1>> getGoodsDetailInfo(@QueryMap Map<String, String> map);

    @GET("{preReqPath}")
    Observable<SsResponse<C1903140zW1>> getGoodsDetailInfoAhead(@Path("preReqPath") String str, @QueryMap Map<String, String> map);

    @GET("{realPath}")
    Observable<SsResponse<C1903140zW1>> getGoodsDetailInfoWhenDowngrade(@Path("realPath") String str, @QueryMap Map<String, String> map);

    @GET("/aweme/v2/poi/user/trade/product/module/info")
    Observable<SsResponse<C1903140zW1>> getGoodsDetailModuleInfo(@QueryMap Map<String, String> map);

    @GET("/aweme/v1/bizcode/product")
    Observable<GoodsBizCodeInfo> getProductBizCode(@Query("product_id") String str);

    @POST("https://dypay.douyin.com/addone/alert/api/error_info/insert_one")
    Single<Object> postApiErrorToFEMonitorPlatform(@Body C16QU c16qu);

    @POST("https://dypay.douyin.com/addone/alert/api/error_info/insert_one")
    Single<Object> postEventToFEMonitorPlatform(@Body C16QW c16qw);

    @POST("/aweme/v2/poi/user/trade/product/decision/update/")
    Single<C1903170zW4> uploadHasSeenData(@Body C16QH c16qh);
}
