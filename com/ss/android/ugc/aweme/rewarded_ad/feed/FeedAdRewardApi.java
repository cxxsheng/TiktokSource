package com.ss.android.ugc.aweme.rewarded_ad.feed;

import X.C412430Fza;
import X.C412440Fzb;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public final class FeedAdRewardApi {
    public static final ReadApi LIZ = (ReadApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ReadApi.class);

    public interface ReadApi {
        @POST("/api/incentive/feed_inspire/done")
        Observable<C412440Fzb> postRewardResult(@Body C412430Fza c412430Fza);
    }
}
