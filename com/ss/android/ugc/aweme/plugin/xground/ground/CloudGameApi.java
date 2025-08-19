package com.ss.android.ugc.aweme.plugin.xground.ground;

import X.C1301370jrQ;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface CloudGameApi {
    public static final C1301370jrQ LIZ = C1301370jrQ.LIZ;

    @GET("/aweme/v1/microapp/cloudgame/info/")
    Observable<CloudGameInfoResponse> getCloudGameInfo(@Query("cloud_game_ids") String str, @Query("source") String str2);
}
