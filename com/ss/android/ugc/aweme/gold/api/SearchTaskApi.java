package com.ss.android.ugc.aweme.gold.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class SearchTaskApi {
    public static final ISearchTaskApi LIZ = (ISearchTaskApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ISearchTaskApi.class);

    /* loaded from: classes19.dex */
    public interface ISearchTaskApi {
        @FormUrlEncoded
        @POST("/aweme/v1/search/finish_gold_task/")
        Observable<SearchExcitationResult> doneSearchTaskCoin(@Field("search_source") String str, @Field("search_page_type") Integer num, @Field("search_gold_flexibility") Integer num2, @Field("query") String str2, @Field("search_id") String str3, @Field("manual_search_excitation") Integer num3, @Field("search_gold_refactor") Integer num4, @Field("token") String str4, @Field("ad_bonus_str") String str5);
    }
}
