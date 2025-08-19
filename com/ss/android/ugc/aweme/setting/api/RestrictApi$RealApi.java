package com.ss.android.ugc.aweme.setting.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.setting.model.CommonResponse;
import com.ss.android.ugc.aweme.setting.model.RestrictInfoResponse;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface RestrictApi$RealApi {
    @GET("/aweme/v1/item/restrict/info/")
    ListenableFuture<RestrictInfoResponse> getRestrictInfo(@Query("target_iid") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/item/restrict/")
    ListenableFuture<CommonResponse> restrictAweme(@Field("target_iid") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/user/restrict/")
    ListenableFuture<CommonResponse> restrictUser(@Field("target_uid") String str);
}
