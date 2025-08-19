package com.ss.android.ugc.aweme.rewarded_ad.feed.nonad;

import X.C448601i5;
import X.C448701i6;
import X.C448801i7;
import X.C448901i8;
import X.C449001i9;
import X.C449101iA;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;
import kotlin.Unit;

/* loaded from: classes40.dex */
public final class FeedRewardVideoApi {
    public static final ReadApi LIZ = (ReadApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ReadApi.class);

    public interface ReadApi {
        @POST("/api/incentive/scene/event")
        Observable<C448601i5<Unit>> postExitFeedReward(@Body C448801i7<C448701i6> c448801i7);

        @POST("/api/incentive/scene/event")
        Observable<C448601i5<JsonObject>> postFeedRewardFetch(@Body C448801i7<C449001i9> c448801i7);

        @POST("/api/incentive/scene/event")
        Observable<C448601i5<C448901i8>> postFeedRewardResult(@Body C448801i7<C449101iA> c448801i7);
    }
}
