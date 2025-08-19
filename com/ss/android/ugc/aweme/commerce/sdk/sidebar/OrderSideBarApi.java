package com.ss.android.ugc.aweme.commerce.sdk.sidebar;

import X.C2185801AZr;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;

/* loaded from: classes42.dex */
public interface OrderSideBarApi {
    public static final C2185801AZr LIZ = C2185801AZr.LIZ;

    @GET("order/counter")
    Single<OrderCountResponse> getOrderLogisticsMessage(@Query("user_id") long j, @Query(Constants.APP_ID) int i, @Query("page_from") String str);

    @POST("order/removeCounterDot")
    Single<CommerceBaseResponse> markOrderLogisticsRead(@Query("user_id") long j, @Query(Constants.APP_ID) int i);
}
