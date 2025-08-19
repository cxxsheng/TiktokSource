package com.ss.android.ugc.aweme.miniapp.anchor;

import com.bytedance.retrofit2.http.MaxLength;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.miniapp.anchor.response.MediumRecommendListResponse;
import com.ss.android.ugc.aweme.miniapp.anchor.response.MediumSearchListResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* loaded from: classes26.dex */
public class AnchorApi {
    public static final IRetrofit LIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ);
    public static final IRetrofitService LIZIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);

    public interface RealApi {
        @GET
        ListenableFuture<String> executeGet(@MaxLength int i, @Url String str);

        @GET("/aweme/v1/anchor/recommend/")
        ListenableFuture<RecommendAnchorResp> fetchRecommendAnchorList(@Query("zip_uri") String str);

        @GET("/web/api/medium/hot/list/")
        ListenableFuture<MediumRecommendListResponse> getMediumRecommendList(@Query("count") int i, @Query("offset") int i2);

        @GET("/web/api/medium/search/")
        ListenableFuture<MediumSearchListResponse> getMediumSearchList(@Query("keyword") String str, @Query("count") int i, @Query("offset") int i2);
    }
}
