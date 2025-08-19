package com.ss.android.ugc.aweme.easyToHard;

import X.C410160Fvv;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public final class OneMoreDetailApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(RealApi.class);

    public interface RealApi {
        @GET("/api/incentive/easy_hard/excitation_ad/one_more/detail")
        Observable<C410160Fvv> getAdOneMoreDetail(@Query("task_key") String str, @Query("rit") int i, @Query("creator_id") long j, @Query("one_more_round") int i2);

        @GET("/luckycat/aweme/v1/task/excitation_ad/one_more/detail")
        Observable<C410160Fvv> getUgOneMoreDetail(@Query("task_key") String str, @Query("rit") int i, @Query("creator_id") long j, @Query("one_more_round") int i2);
    }
}
