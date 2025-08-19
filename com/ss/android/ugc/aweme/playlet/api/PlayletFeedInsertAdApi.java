package com.ss.android.ugc.aweme.playlet.api;

import X.C1697710uAg;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes28.dex */
public interface PlayletFeedInsertAdApi {
    public static final C1697710uAg LIZ = C1697710uAg.LIZ;

    @GET("/aweme/v1/series/ad_get/")
    Observable<PlayletResponse> getPlayletAd(@Query("series_id") String str, @Query(Scene.SCENE_SERVICE) String str2, @Query("series_extra_params") String str3);
}
