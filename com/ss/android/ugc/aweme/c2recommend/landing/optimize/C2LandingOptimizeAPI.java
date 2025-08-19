package com.ss.android.ugc.aweme.c2recommend.landing.optimize;

import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class C2LandingOptimizeAPI {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(CameraPositionSearchWaitTime.DEFAULT));

    public interface API {
        @POST("aweme/v2/content/consume/fall/record/update/")
        Object updateConsumeStrategy(@Query("type") int i, @Query("time") long j, @Query("exp_id") long j2, @Query("day") int i2, @Query("click_times") int i3, @Query("last_duration") int i4, @Query("leave_times") int i5, @Query("protection_time") int i6, Continuation<? super BaseResponse> continuation);
    }
}
