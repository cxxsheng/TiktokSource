package com.ss.android.ugc.aweme.openplatform_ofg_impl.ofgapi;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface NetApi {
    @FormUrlEncoded
    @POST("/aweme/v1/open/jsb/list/")
    Call<String> getOpenJsbList(@Field("config_json") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/open/sdk/list/")
    Call<String> getOpenSdkList(@Field("client_key") String str);
}
