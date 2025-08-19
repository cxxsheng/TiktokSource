package com.ss.android.ugc.gamora.recorder.recommendsticker.data;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface MRSApiService {
    @GET("/aweme/v1/music/effect/recommend/")
    Observable<Object> fetchMusicRecommendStickers(@Query("music_id") String str, @Query("effect_sdk_version") String str2);
}
