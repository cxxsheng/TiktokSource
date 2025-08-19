package com.ss.android.ugc.aweme.profile.fansshake;

import bolts.Task;
import com.bytedance.scene.Scene;
import java.util.List;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public interface FansUrgeApi {
    @POST("/aweme/v1/update/urge/")
    Task<UpdateUrgeResponse> updateUrge(@Query("user_id") String str, @Query("extra_urge_type") List<String> list, @Query(Scene.SCENE_SERVICE) String str2);

    @POST("/aweme/v1/commit/urge/")
    Task<CommitUrgeResponse> urge(@Query("user_id") String str, @Query("extra_urge_type") List<String> list, @Query(Scene.SCENE_SERVICE) String str2);
}
