package com.ss.android.ugc.aweme.sdk.wallet.module.withdraw;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes35.dex */
public interface AliPayApi {
    @FormUrlEncoded
    @POST("wallet/alipay/bind/")
    ListenableFuture<BaseResponse> checkBindResult(@Field("live_id") int i, @Field("bind_type") int i2, @Field("auth_result") String str);
}
