package com.ss.android.ugc.aweme.c2page.impl.search.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public final class C2FeedSearchApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);

    /* loaded from: classes20.dex */
    public interface RealApi {
        @GET("/api/suggest_words/")
        Observable<SuggestWordResponse> sugWordsObservable(@Query("from_group_id") String str, @Query("pd") String str2, @Query("category_name") String str3, @Query("business_id") String str4);
    }
}
