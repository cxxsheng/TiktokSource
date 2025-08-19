package com.ss.android.ugc.aweme.feelgood.client;

import X.C2318608w1;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface IRecommendFeedbackSubmitApi {
    public static final C2318608w1 LIZ = C2318608w1.LIZ;

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/athena/survey/platform/task/show")
    Object report(@Body JsonObject jsonObject, Continuation<? super BaseResponse> continuation);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/athena/survey/platform/task/submit")
    Object submit(@Body JsonObject jsonObject, Continuation<? super BaseResponse> continuation);
}
