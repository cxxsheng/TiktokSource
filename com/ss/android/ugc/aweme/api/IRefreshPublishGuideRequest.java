package com.ss.android.ugc.aweme.api;

import X.C1139710feg;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public interface IRefreshPublishGuideRequest {
    @GET("/luckycat/aweme/v1/creation/publish_guide")
    Observable<C1139710feg<Object>> getRefreshPublishGuide(@Query("retry_times") int i, @Query("limit_times") int i2);
}
