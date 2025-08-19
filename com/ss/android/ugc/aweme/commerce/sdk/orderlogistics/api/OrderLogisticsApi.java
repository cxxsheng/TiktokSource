package com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.api;

import X.C2185851AZw;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.model.OrderLogisticsData;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;

/* loaded from: classes42.dex */
public interface OrderLogisticsApi {
    public static final C2185851AZw LIZ = C2185851AZw.LIZ;

    @GET("aweme/v1/commerce/order/counter/")
    Single<OrderLogisticsData> getOrderLogisticsMessage(@Query("user_id") long j, @Query(Constants.APP_ID) int i, @Query("page_from") String str);

    @GET("aweme/v1/commerce/order/displayCounter/")
    Single<OrderLogisticsData> markOrderLogisticsRead(@Query("user_id") long j, @Query("UpdateSendId") String str);
}
