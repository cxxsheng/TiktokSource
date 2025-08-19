package com.ss.android.ugc.gamora.recorder.choosemusic.recommend;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes9.dex */
public interface RecommendMusicApi {
    @GET("/aweme/v1/music/recommend/effect/")
    Observable<RecommendMusic> getRecommendMusic(@Query("effect_id") String str, @Query("resource_id") String str2, @Query("creation_id") String str3, @Query("content_type") String str4, @Query("channel_id") Integer num, @Query("context_info") String str5);

    @GET("/aweme/v1/music/detail/")
    Observable<SimpleMusic> queryMusic(@Query("music_id") String str);
}
