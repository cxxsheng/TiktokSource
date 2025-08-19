package com.bytedance.ies.ugc.aweme.hangout.feed.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class HangoutSearchApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);

    /* loaded from: classes20.dex */
    public interface RealApi {
        @GET("/api/suggest_words/")
        Observable<SuggestWordResponse> sugWordsObservable(@Query("business_id") String str, @Query("penetrate_params") String str2);
    }
}
