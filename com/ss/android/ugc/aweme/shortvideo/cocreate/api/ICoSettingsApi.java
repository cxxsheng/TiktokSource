package com.ss.android.ugc.aweme.shortvideo.cocreate.api;

import X.C414930G8q;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface ICoSettingsApi {
    public static final C414930G8q LIZ = C414930G8q.LIZ;

    @GET("/aweme/v1/co/settings/")
    Call<CoSettingsResponse> fetchSettings(@Query("enter_from") String str, @Query("aweme_type") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/co/info/")
    Call<GetCoInfoResponse> verifyImportInfo(@Field("co_type") int i, @Field("co_token") String str);
}
