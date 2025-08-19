package com.ss.android.ugc.aweme.favorites.api;

import X.C2361031HNq;
import com.ss.android.ugc.aweme.favorites.bean.PlayletCollectionResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes48.dex */
public interface PlayletCollectionApi {
    public static final C2361031HNq LIZ = C2361031HNq.LIZ;

    @GET("/aweme/v1/series/collections/")
    Observable<PlayletCollectionResponse> getMixCollection(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("count") int i, @Query("cursor") long j, @Query("mix_ids") String str3);

    @GET("/aweme/v1/series/list/")
    Observable<PlayletCollectionResponse> getProfileVideoMixList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("count") int i, @Query("cursor") long j, @Query("show_live_replay_strategy") int i2, @Query("has_series_tab") boolean z);
}
