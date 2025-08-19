package com.bytedance.android.livesdk.vscore_api.paidlive.ability.common;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import kotlin.coroutines.Continuation;

/* loaded from: classes45.dex */
public interface EntPreloadApi {
    @POST("/douyin/entertainment/order/buy_panel")
    Object getBuyPanel(@Body JsonObject jsonObject, Continuation<? super JsonObject> continuation);
}
