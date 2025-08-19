package com.ss.android.ugc.aweme.search.common.middlebff.api;

import com.bytedance.retrofit2.Call;
import com.google.gson.JsonObject;
import java.util.HashMap;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

/* loaded from: classes2.dex */
public interface ECMiddlePageBffApi {
    @POST("/aweme/v2/ecom/search/mid_page/section_data")
    Call<JsonObject> requestMiddlePageBff(@Body HashMap<String, Object> map);

    @GET("/aweme/v2/ecom/search/middle_page/")
    Call<JsonObject> requestNewerData(@QueryMap(encoded = true) HashMap<String, Object> map);
}
