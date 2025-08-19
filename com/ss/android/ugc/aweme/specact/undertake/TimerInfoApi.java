package com.ss.android.ugc.aweme.specact.undertake;

import X.C411800FyZ;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class TimerInfoApi {
    public static final Api LIZ = (Api) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(Api.class);

    public interface Api {
        @GET("/aweme/ughun/incentive/diversion/timer_info/")
        Observable<C411800FyZ> report(@Query("cross_token") String str);
    }
}
