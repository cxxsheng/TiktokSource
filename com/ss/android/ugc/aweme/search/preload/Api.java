package com.ss.android.ugc.aweme.search.preload;

import X.C1166010gL6;
import bolts.Task;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import retrofit2.http.GET;

/* loaded from: classes20.dex */
public interface Api {
    public static final C1166010gL6 LIZ = C1166010gL6.LIZ;

    @GET("/aweme/v1/search/forecast/")
    @Priority(3)
    Task<SearchForecastDataResponse> fetchSchema(@Query("keyword") String str, @Query("count") int i);
}
