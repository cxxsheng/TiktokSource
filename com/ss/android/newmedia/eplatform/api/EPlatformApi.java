package com.ss.android.newmedia.eplatform.api;

import bolts.Task;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import retrofit2.http.Field;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface EPlatformApi {
    @FormUrlEncoded
    @POST("/aweme/v1/saiyan/seclink/verify/")
    Task<EPlatformSafetyResponse> hostVerify(@Field("target") String str);
}
