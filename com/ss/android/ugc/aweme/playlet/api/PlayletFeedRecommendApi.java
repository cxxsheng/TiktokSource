package com.ss.android.ugc.aweme.playlet.api;

import X.C412240FzH;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes28.dex */
public interface PlayletFeedRecommendApi {
    public static final C412240FzH LIZ = C412240FzH.LIZ;

    @GET("/aweme/v1/series/inspire/suggest/")
    Observable<PlayletFeedInspireRecommendResponse> getInspireRecommendPlaylet(@Query("inspire_type") int i, @Query("count") int i2, @Query("cursor") long j);

    @GET("/aweme/v1/series/suggest/")
    Observable<PlayletFeedRecommendResponse> getRecommendPlaylet(@Query("current_series_id") String str, @Query("count") int i, @Query("series_id") String str2, @Query("suggest_type") int i2, @Query("cursor") long j);
}
