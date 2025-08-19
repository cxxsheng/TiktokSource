package com.bytedance.android.shopping.skubuy.platform.data.api;

import X.C355860DqX;
import X.C356130Dqy;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes53.dex */
public interface SkuBuyApi {
    @POST("/order/component/createOrder/")
    Object createOrder(@Body C356130Dqy c356130Dqy, @QueryMap Map<String, Object> map, Continuation<? super SsResponse<C355860DqX>> continuation);
}
