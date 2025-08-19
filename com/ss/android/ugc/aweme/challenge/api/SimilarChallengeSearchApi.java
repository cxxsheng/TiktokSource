package com.ss.android.ugc.aweme.challenge.api;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.challenge.model.SearchChallengeList;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SimilarChallengeSearchApi {
    public static final RealApi LIZ = (RealApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(RealApi.class);

    public interface RealApi {
        @FormUrlEncoded
        @POST("/aweme/v1/challenge/search/")
        Observable<SearchChallengeList> searchChallengeList(@Field("cursor") long j, @Field("keyword") String str, @Field("count") int i, @Field("source") String str2, @Field("search_source") String str3, @Field("search_id") String str4, @Field("query_correct_type") int i2, @Field("enter_from") String str5, @Field("search_channel") String str6);
    }

    public static Observable LIZ(long j, String keyword, String searchId) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Observable<SearchChallengeList> observableObserveOn = LIZ.searchChallengeList(j, keyword, 20, "related_hashtag", "related_hashtag", searchId, 0, "tag_detail", "aweme_challenge").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
