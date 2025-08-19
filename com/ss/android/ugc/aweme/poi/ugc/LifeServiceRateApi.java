package com.ss.android.ugc.aweme.poi.ugc;

import X.C1908570zem;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes32.dex */
public interface LifeServiceRateApi {
    public static final C1908570zem LIZ = C1908570zem.LIZ;

    @GET("/aweme/v1/life/rate/feed/v2/")
    Observable<SsResponse<JsonObject>> getRateList(@Query("location_permission") int i, @Query("router_url") String str);

    @GET("/aweme/v1/life/rate/feed/v2/")
    Observable<String> getRateListStr(@Query("location_permission") int i, @Query("router_url") String str);
}
