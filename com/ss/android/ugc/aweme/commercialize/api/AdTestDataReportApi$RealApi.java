package com.ss.android.ugc.aweme.commercialize.api;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import retrofit2.http.Headers;

/* loaded from: classes45.dex */
public interface AdTestDataReportApi$RealApi {
    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/query/")
    Observable<Object> reportAdTestData(@Body JsonObject jsonObject);
}
