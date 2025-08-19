package com.ss.android.ugc.aweme.feed.detail_page_panel.api;

import X.C411230Fxe;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface DPPPlayletApi {
    public static final C411230Fxe LIZ = C411230Fxe.LIZ;

    @GET("/aweme/v1/series/card/feed/")
    Observable<DPPPlayletResponse> getPlayletCardFeed(@Query("offset") int i, @Query("count") int i2, @Query("guide_series_id_list") String str, @Query(Scene.SCENE_SERVICE) String str2, @Query("content_type") int i3);
}
