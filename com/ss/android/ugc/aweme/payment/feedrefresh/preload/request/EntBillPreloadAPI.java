package com.ss.android.ugc.aweme.payment.feedrefresh.preload.request;

import com.google.gson.JsonObject;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface EntBillPreloadAPI {
    @POST("/douyin/entertainment/order/buy_panel")
    Object getBuyPanel(@Body JsonObject jsonObject, Continuation<? super JsonObject> continuation);

    @POST("/douyin/entertainment/order/vip_buy_panel")
    Object getVIPBuyPanel(@Body JsonObject jsonObject, Continuation<? super JsonObject> continuation);
}
