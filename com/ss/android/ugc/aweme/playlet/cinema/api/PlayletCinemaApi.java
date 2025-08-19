package com.ss.android.ugc.aweme.playlet.cinema.api;

import X.C1488205lN;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.HashMap;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface PlayletCinemaApi {
    public static final C1488205lN LIZ = C1488205lN.LIZ;

    @GET("/aweme/v1/series/card/feed/")
    Call<PlayletCinemaResponse> getPlayletCinemaCardFeed(@Query("offset") int i, @Query("count") int i2, @Query(Scene.SCENE_SERVICE) String str, @Query("enter_from") String str2, @Query("content_type") int i3, @Query("conditions") String str3, @Header("x-tt-request-tag") String str4);

    @GET("/aweme/v1/series/card/feed/")
    Observable<PlayletCinemaResponse> getPlayletCinemaCardFeed(@Query("offset") int i, @Query("count") int i2, @Query("content_type") int i3, @Query("insert_series_id_list") String str, @Header("x-tt-request-tag") String str2);

    @GET("/aweme/v1/series/card/feed/")
    Observable<JsonObject> getPlayletCinemaCardFeed(@QueryMap HashMap<String, String> map);
}
