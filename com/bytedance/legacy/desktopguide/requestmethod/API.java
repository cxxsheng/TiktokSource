package com.bytedance.legacy.desktopguide.requestmethod;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;

/* loaded from: classes54.dex */
public interface API {
    @FormUrlEncoded
    @POST("/marketing/reach/widget/desktop_component")
    Call<Object> requestSceneStrategyConfig(@Header("x-tt-request-tag") String str, @Field("business_id") String str2, @Field("data") String str3, @Query("brand_sys_version") int i);
}
