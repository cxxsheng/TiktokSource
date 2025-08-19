package com.ss.android.ugc.aweme.poi.api;

import bolts.Task;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.poi.model.UserCouponCommitResponse;
import com.ss.android.ugc.aweme.poi.model.UserCouponGetResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.Field;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class UserCouponApi {
    public static final API LIZ = (API) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(API.class);

    public interface API {
        @FormUrlEncoded
        @POST("/aweme/v1/profile/coupon/commit/")
        Task<UserCouponCommitResponse> commitUserProfileCoupon(@Field("activity_id") long j, @Field("to_user_id") long j2, @Query("material_id") String str, @Query("extra_info") String str2);

        @GET("/aweme/v1/profile/coupon/get/")
        Task<UserCouponGetResponse> getUserProfileCoupon(@Query("activity_id") long j, @Query("to_user_id") long j2, @Query("material_id") String str, @Query("extra_info") String str2);
    }
}
