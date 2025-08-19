package com.ss.android.ugc.aweme.longvideoplus.ad.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.QueryMap;

/* loaded from: classes36.dex */
public interface MLVideoMidAdsRequestApi {
    @GET("/aweme/v1/long/video/insertion/ad")
    Observable<MLVideoMidAdsResponse> requestAds(@Query("aweme_id") String str, @Query("is_horizontal") boolean z, @Query("video_type") int i, @Query("request_type") int i2, @QueryMap Map<String, String> map);
}
