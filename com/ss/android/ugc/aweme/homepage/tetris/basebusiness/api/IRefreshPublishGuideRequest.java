package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.api;

import X.C1139710feg;
import X.C963750b4s;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public interface IRefreshPublishGuideRequest {
    @GET("/luckycat/aweme/v1/creation/publish_guide")
    Observable<C1139710feg<C963750b4s>> getRefreshPublishGuide(@Query("retry_times") int i, @Query("limit_times") int i2);
}
