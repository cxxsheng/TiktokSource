package com.ss.android.ugc.aweme.feed.recommend.api;

import X.C411410Fxw;
import com.ss.android.ugc.aweme.feed.dislike.RecommendFriendsResponse;
import com.ss.android.ugc.aweme.feed.dislike.RecommendStatusResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public interface RecommendToFriendsApi {
    public static final C411410Fxw LIZ = C411410Fxw.LIZ;

    @POST("/aweme/v1/familiar/recommend/cancel/")
    Observable<RecommendFriendsResponse> cancelRecommend(@Query("type") long j, @Query("source") long j2, @Query("item_id") long j3, @Query("preview") long j4);

    @GET("/aweme/v1/familiar/recommend/status/")
    Observable<RecommendStatusResponse> getRecommendStatus(@Query("type") long j, @Query("source") long j2, @Query("item_id") long j3, @Query("recommend_status") long j4);

    @POST("/aweme/v1/familiar/recommend/submit/")
    Observable<RecommendFriendsResponse> recommend(@Query("type") long j, @Query("source") long j2, @Query("item_id") long j3, @Query("preview") long j4);
}
