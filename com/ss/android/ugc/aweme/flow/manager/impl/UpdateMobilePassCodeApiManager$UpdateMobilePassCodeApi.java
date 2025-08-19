package com.ss.android.ugc.aweme.flow.manager.impl;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface UpdateMobilePassCodeApiManager$UpdateMobilePassCodeApi {
    @GET("aweme/v1/carrier_flow/mobile/pcid/upload/")
    ListenableFuture<BaseResponse> upload(@Query("mobile_pcid") String str);
}
