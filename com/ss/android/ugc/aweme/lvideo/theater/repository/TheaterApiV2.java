package com.ss.android.ugc.aweme.lvideo.theater.repository;

import com.bytedance.retrofit2.Call;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendResp;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockListResp;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface TheaterApiV2 {
    @GET("/aweme/v1/long/video/entity")
    Call<BlockListResp> getAmonV1(@Query("entity_id") String str, @Query("id_type") int i, @Query("count") int i2, @Query("offset") int i3, @Query("theater_from") Integer num, @Query(Scene.SCENE_SERVICE) String str2);

    @GET("/aweme/v1/long/video/feed")
    Call<RecommendResp> getRecommendV1(@Query("loop") int i, @Query("source") int i2);
}
