package com.ss.android.ugc.aweme.scanredirect;

import X.C1523080pd1;
import com.bytedance.retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes26.dex */
public interface LifeServiceScanRedirectApi {
    public static final C1523080pd1 LIZ = C1523080pd1.LIZ;

    @GET("/aweme/v1/poi_api/life/scan/redirect/")
    Call<LifeServiceScanRedirectResponse> redirect(@Query("origin_url") String str);
}
