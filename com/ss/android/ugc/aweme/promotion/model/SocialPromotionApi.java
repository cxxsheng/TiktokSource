package com.ss.android.ugc.aweme.promotion.model;

import X.C1678400tfX;
import X.C959810ayW;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* loaded from: classes28.dex */
public interface SocialPromotionApi {
    public static final C1678400tfX LIZ = C1678400tfX.LIZ;

    @GET("/aweme/v1/social/familiar/settings/")
    Object fetchFamiliarSettings(Continuation<? super SocialFamiliarSettingData> continuation);

    @Headers({"Content-Type: application/json; charset=utf-8"})
    @POST("/aweme/v1/fpp/trigger/")
    Object triggerTask(@Body C959810ayW c959810ayW, Continuation<? super PromotionTriggerResponse> continuation);
}
