package com.ss.android.ugc.aweme.poi.rate.api;

import X.AnonymousClass1670;
import bolts.Task;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.poi.rate.model.PoiRateFlowFeedResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public interface PoiRateFlowFeedApi {
    public static final AnonymousClass1670 LIZ = AnonymousClass1670.LIZ;

    @GET("/aweme/v1/poi/tag/rate/list/item/")
    Task<PoiRateFlowFeedResponse> getRateFlowFeedResponse(@Query("poi_id") String str, @Query("label_type") int i, @Query("label_id") long j, @Query("top_rate_id") String str2, @Query("cursor") long j2, @Query("count") int i2, @Query(Scene.SCENE_SERVICE) int i3);
}
