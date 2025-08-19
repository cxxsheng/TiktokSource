package com.bytedance.android.marketing.sdk.impl.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import java.util.Map;

/* loaded from: classes20.dex */
public interface GrowthApi {
    @POST("/growth/marketing_express/meGetMarketingResourceV2/")
    Call<MarketingResourceResponse> getMarketingResource(@HeaderMap Map<String, String> map, @Body MarketingResourceRequestBody marketingResourceRequestBody);
}
