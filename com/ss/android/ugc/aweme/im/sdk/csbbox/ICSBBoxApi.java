package com.ss.android.ugc.aweme.im.sdk.csbbox;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface ICSBBoxApi {
    @FormUrlEncoded
    @POST("https://aweme.snssdk.com/aweme/v1/user/set/settings/")
    Observable<BaseResponse> setItem(@Field("field") String str, @Field("value") int i);

    @FormUrlEncoded
    @POST("https://aweme.snssdk.com/aweme/v1/user/set/settings/")
    Observable<BaseResponse> setItem(@Field("field") String str, @Field("value") String str2);
}
