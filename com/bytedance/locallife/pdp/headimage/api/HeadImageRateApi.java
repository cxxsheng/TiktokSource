package com.bytedance.locallife.pdp.headimage.api;

import X.C1018570cVI;
import X.C347270Dcg;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes17.dex */
public interface HeadImageRateApi {
    public static final C1018570cVI LIZ = C1018570cVI.LIZ;

    @GET("/aweme/v1/life/rate/feed/v2/")
    Observable<SsResponse<C347270Dcg>> getRateInfo(@QueryMap Map<String, String> map);
}
