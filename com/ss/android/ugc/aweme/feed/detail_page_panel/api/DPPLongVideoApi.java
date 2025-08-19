package com.ss.android.ugc.aweme.feed.detail_page_panel.api;

import X.C411210Fxc;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface DPPLongVideoApi {
    public static final C411210Fxc LIZ = C411210Fxc.LIZ;

    @GET("/aweme/v1/long/video/related/")
    Observable<DPPLongVideoResponse> getCardFeed(@Query("aweme_id") String str, @Query("album_id") String str2, @Query("album_item_id") String str3, @Query("episode_id") String str4, @Query("offset") int i, @Query("request_params") String str5);
}
