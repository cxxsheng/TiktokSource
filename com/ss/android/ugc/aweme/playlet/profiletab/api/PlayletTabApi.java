package com.ss.android.ugc.aweme.playlet.profiletab.api;

import X.C412290FzM;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.playlet.profiletab.model.PlayletTabListResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface PlayletTabApi {
    public static final C412290FzM LIZ = C412290FzM.LIZ;

    @GET("/aweme/v1/series/tab/list/")
    ListenableFuture<PlayletTabListResponse> getPlayletTabList(@Query("cursor") long j, @Query("count") int i, @Query("user_id") String str, @Query("sec_user_id") String str2, @Query(Scene.SCENE_SERVICE) String str3, @Query("watched_item_id") String str4, @Query("watched_series_id") String str5, @Query("watched_episode") Long l);
}
