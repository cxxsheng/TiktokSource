package com.ss.android.ugc.aweme.game;

import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface GameApiService {
    @GET("/tfe/route/micro_api/list/v1")
    Observable<GameCoverResponse> getGameCover(@Query("offset") int i, @Query("limit") int i2, @Query("source") String str);

    @GET("/tfe/route/micro_api/list/v1")
    Observable<GameDebugResponse> getGameDebugInfo(@Query(Scene.SCENE_SERVICE) String str, @Query("source") String str2);
}
