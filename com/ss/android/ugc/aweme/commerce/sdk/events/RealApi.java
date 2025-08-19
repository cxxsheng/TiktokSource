package com.ss.android.ugc.aweme.commerce.sdk.events;

import bolts.Task;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes18.dex */
public interface RealApi {
    @FormUrlEncoded
    @POST("/aweme/v2/shop/user/behavior/")
    Task<Object> post(@Field("data") String str, @Field("meta_param") String str2);
}
