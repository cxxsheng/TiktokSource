package com.ss.android.ugc.aweme.bizmodule.common.commonresource;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import okhttp3.RequestBody;

/* loaded from: classes40.dex */
public final class NearbyCouponApi {
    public static final /* synthetic */ int LIZ = 0;

    public interface ICouponRetrofitApi {
        @POST("/aweme/v1/life/mall/send_launch/")
        Call<SendLaunchResponse> request(@Body RequestBody requestBody);
    }
}
