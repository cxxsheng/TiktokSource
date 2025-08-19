package com.ss.android.ugc.aweme.follower;

import X.C115W;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.storage.model.LocalBasicUserFetchResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface IBasicUserFetchApi {
    public static final C115W LIZ = C115W.LIZ;

    @GET("/aweme/v1/local/user/list/")
    Observable<LocalBasicUserFetchResponse> fetchBasicUserResponse(@Query("sec_uid") String str, @Query(Scene.SCENE_SERVICE) int i, @Query("source") int i2, @Query("last_full_time") long j, @Query("max_time") long j2, @Query("last_cursor") long j3);
}
