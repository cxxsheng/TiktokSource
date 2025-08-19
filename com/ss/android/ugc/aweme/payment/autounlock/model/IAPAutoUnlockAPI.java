package com.ss.android.ugc.aweme.payment.autounlock.model;

import com.google.gson.JsonObject;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface IAPAutoUnlockAPI {
    @POST("/douyin/entertainment/order/buy_panel")
    Object getBuyPanel(@Body JsonObject jsonObject, Continuation<? super IAPAutoUnlockOrderBuyPanelResponse> continuation);

    @POST("/douyin/entertainment/order/buy")
    Object orderBuy(@Body JsonObject jsonObject, Continuation<? super IAPAutoUnlockOrderBuyResponse> continuation);
}
