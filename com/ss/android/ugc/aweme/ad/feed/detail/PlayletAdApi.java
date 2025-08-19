package com.ss.android.ugc.aweme.ad.feed.detail;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes28.dex */
public interface PlayletAdApi {
    @GET("/api/ad/v1/inspire/")
    Observable<PlayletResponse> getPlayletAdInner(@Query("playlet_id") String str, @Query("playlet_author_id") String str2, @Query("playlet_item_id") String str3, @Query("rit_identity") Integer num, @Query("playlet_extra") String str4, @Query("playlet_scene") String str5, @Query("client_extra_params") String str6);
}
