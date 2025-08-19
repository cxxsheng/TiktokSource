package com.ss.android.ugc.aweme.familiar.api;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.familiar.model.DuetSingAwemeResponse;
import io.reactivex.Single;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface DuetSingFeedApi {
    @GET("/aweme/v1/duetsing/aweme/")
    Single<DuetSingAwemeResponse> feedList(@Query("cursor") long j, @Query("count") long j2, @Query(Scene.SCENE_SERVICE) long j3);
}
