package com.ss.android.ugc.aweme.payment.insert;

import X.C13IV;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.payment.api.EntertainmentPredictResponse;
import kotlin.coroutines.Continuation;

/* loaded from: classes36.dex */
public interface EntertainmentInspireApi {
    public static final C13IV LIZ = C13IV.LIZ;

    @GET("/api/ad/v1/inspire/")
    Object getPlayletAd(@Query("playlet_id") String str, @Query("playlet_author_id") String str2, @Query("playlet_item_id") String str3, @Query("rit_identity") Integer num, @Query("playlet_extra") String str4, @Query("playlet_scene") String str5, @Query("client_extra_params") String str6, @Query("series_id") String str7, @Query("product_id") Long l, @Query("series_idx") Long l2, @Query("finish_video_duration") Integer num2, @Query("video_duration") Integer num3, @Query("client_side_params") String str8, @Query("server_side_params") String str9, @Query("total_episode") Integer num4, Continuation<? super EntertainmentPredictResponse> continuation);
}
