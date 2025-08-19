package com.ss.android.ugc.aweme.poi.profile.craftsman;

import X.C1350090l80;
import com.bytedance.retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface CraftsmanScanRedirectApi {
    public static final C1350090l80 LIZ = C1350090l80.LIZ;

    @GET("/data/v1/life/compr/craftsman/schema")
    Call<CraftsmanScanRedirectResponse> redirect(@Query("origin_url") String str);
}
