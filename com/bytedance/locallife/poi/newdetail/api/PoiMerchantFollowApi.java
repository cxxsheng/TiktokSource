package com.bytedance.locallife.poi.newdetail.api;

import com.bytedance.locallife.model.response.BaseResponse;
import io.reactivex.Single;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface PoiMerchantFollowApi {
    @GET("/aweme/v1/commit/follow/user/")
    Single<BaseResponse> followMerchantUser(@Query("user_id") String str, @Query("type") int i, @Query("from") int i2, @Query("from_pre") int i3, @Query("from_action") int i4, @Query("channel_id") int i5);
}
