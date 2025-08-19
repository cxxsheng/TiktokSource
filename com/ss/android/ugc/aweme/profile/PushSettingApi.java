package com.ss.android.ugc.aweme.profile;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Single;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes33.dex */
public interface PushSettingApi {
    @FormUrlEncoded
    @POST("/aweme/v1/user/set/settings/")
    Single<BaseResponse> setItem(@Field("field") String str, @Field("value") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/user/set/settings/")
    Single<BaseResponse> setItem(@Field("field") String str, @Field("value") String str2);

    @FormUrlEncoded
    @POST("/aweme/v1/user/set/settings/")
    Single<BaseResponse> setItemV2(@Field("field") String str, @Field("value_str") String str2);
}
