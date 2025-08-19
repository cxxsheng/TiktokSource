package com.ss.android.ugc.aweme.discover.lynx;

import bolts.Task;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface Api {
    @GET("/aweme/v1/search/forecast/")
    @Priority(3)
    Task<ForecastDataResponse> fetchSchema(@Query("keyword") String str, @Query("count") int i);
}
