package com.ss.android.ugc.aweme.poi.api;

import bolts.Task;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.poi.model.PoiCouponScopeResponse;
import com.ss.android.ugc.aweme.poi.model.PoiHalfCardInfoResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class PoiHalfCardApi {
    public static final RealApi LIZ = (RealApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(RealApi.class);

    public interface RealApi {
        @GET("/aweme/v1/poi/coupon/scopelist/")
        Task<PoiCouponScopeResponse> getPoiCouponScopeResp(@Query("location_permission") int i, @Query("coupon_id") int i2, @Query("code_id") String str, @Query("cursor") long j, @Query("count") int i3, @Query("city_code") String str2);

        @GET("/aweme/v1/poi/halfcard/")
        Task<PoiHalfCardInfoResponse> getPoiHalfCardResp(@Query("poi_id") String str);
    }
}
