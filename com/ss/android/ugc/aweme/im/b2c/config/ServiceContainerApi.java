package com.ss.android.ugc.aweme.im.b2c.config;

import X.C01LV;
import com.bytedance.retrofit2.http.Header;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* loaded from: classes29.dex */
public interface ServiceContainerApi {
    @GET("/aweme/v1/im/service/config/global/")
    Object getBConfig(@Header("x-tt-request-tag") String str, Continuation<? super GetServiceContainerGlobalConfigResponse> continuation);

    @POST("/aweme/v1/im/service/config/global/")
    Object getBConfigNew(@Header("x-tt-request-tag") String str, @Body C01LV c01lv, Continuation<? super GetServiceContainerGlobalConfigResponse> continuation);
}
