package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import com.ss.android.ugc.aweme.services.video.ISicilyCacheManager;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public interface SicilyAnchorCacheApi {
    @GET("/aweme/v1/wanna/sicily/effect/")
    Observable<ISicilyCacheManager.SicilyAnchorResponse> getAnchorData(@Query("source_info") String str);
}
