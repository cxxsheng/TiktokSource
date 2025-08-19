package com.ss.android.ugc.aweme.bizmodule.common.userdatacollect;

import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes6.dex */
public final class UserDataCollectApi {
    public static final Lazy<UserDataCollectRetrofitApi> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(387));

    public interface UserDataCollectRetrofitApi {
        @GET("/aweme/v1/mall/user_data_collect/")
        Call<BaseResponse> requestUserDataCollect(@Query("enter_from") String str, @Query("life_homepage_fresh_type") String str2, @Query("action") String str3, @Query("nearby_app_session") String str4);
    }
}
