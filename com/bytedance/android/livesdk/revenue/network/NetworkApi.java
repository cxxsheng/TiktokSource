package com.bytedance.android.livesdk.revenue.network;

import X.C1430970nES;
import X.C1478160oSZ;
import com.bytedance.android.live.base.annotation.SkipLivePBCheck;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;

/* loaded from: classes25.dex */
public interface NetworkApi {
    @SkipLivePBCheck
    @GET
    Observable<ExtraResponse<List<C1478160oSZ>, C1430970nES>> getRequest(@Url String str, @QueryMap Map<String, String> map, @QueryMap ProxyRetrofitQueryMap proxyRetrofitQueryMap, @HeaderMap Map<String, String> map2);

    @SkipLivePBCheck
    @GET
    Observable<ExtraResponse<List<C1478160oSZ>, C1430970nES>> getRequest(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);

    @POST
    @SkipLivePBCheck
    Observable<ExtraResponse<List<C1478160oSZ>, C1430970nES>> postJsonRequest(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2, @Body JsonObject jsonObject);

    @FormUrlEncoded
    @POST
    @SkipLivePBCheck
    Observable<ExtraResponse<List<C1478160oSZ>, C1430970nES>> postRequest(@Url String str, @QueryMap Map<String, String> map, @QueryMap ProxyRetrofitQueryMap proxyRetrofitQueryMap, @FieldMap Map<String, String> map2, @FieldMap ProxyRetrofitQueryMap proxyRetrofitQueryMap2, @HeaderMap Map<String, String> map3);

    @FormUrlEncoded
    @POST
    @SkipLivePBCheck
    Observable<ExtraResponse<List<C1478160oSZ>, C1430970nES>> postRequest(@Url String str, @QueryMap Map<String, String> map, @FieldMap Map<String, String> map2, @HeaderMap Map<String, String> map3);
}
