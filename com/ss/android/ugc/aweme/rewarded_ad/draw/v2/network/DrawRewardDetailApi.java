package com.ss.android.ugc.aweme.rewarded_ad.draw.v2.network;

import X.C1920180zxV;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;

/* loaded from: classes33.dex */
public final class DrawRewardDetailApi {
    public static final ReadApi LIZ = (ReadApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ReadApi.class);

    /* loaded from: classes40.dex */
    public interface ReadApi {
        @GET("/luckycat/aweme/v1/task/excitation_ad/detail")
        Observable<C1920180zxV> getDrawDetail(@Query("current_round") int i, @Query("ecpm_list") String str, @Query("reward_type") int i2);
    }
}
