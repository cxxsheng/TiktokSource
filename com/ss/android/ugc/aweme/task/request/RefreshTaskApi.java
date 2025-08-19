package com.ss.android.ugc.aweme.task.request;

import X.C1104740ekH;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import io.reactivex.Observable;
import kotlin.jvm.internal.ALambdaS120S1000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RefreshTaskApi {
    public static final API LIZ = (API) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(API.class);

    public interface API {
        @GET("/aweme/ughun/incentive/refresh_task/")
        Observable<C1104740ekH> refreshTask(@Query("enter_from") String str, @retrofit2.http.Query("batch_id") String str2, @retrofit2.http.Query("total_not_incentive_share") Integer num, @retrofit2.http.Query("ignore_incentive_share_days") Integer num2);
    }

    public static void LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS120S1000000_25 aLambdaS120S1000000_25 = new ALambdaS120S1000000_25(enterFrom, 5);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS120S1000000_25);
    }
}
