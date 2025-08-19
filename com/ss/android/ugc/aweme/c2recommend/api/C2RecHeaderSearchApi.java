package com.ss.android.ugc.aweme.c2recommend.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public final class C2RecHeaderSearchApi {
    public static final SearchApi LIZ = (SearchApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(SearchApi.class);

    /* loaded from: classes19.dex */
    public interface SearchApi {
        @GET("/api/suggest_words/")
        Observable<SuggestWordResponse> sugWordsObservable(@Query("business_id") String str, @Query("penetrate_params") String str2);
    }
}
