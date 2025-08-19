package com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch;

import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes2.dex */
public interface MallPreFetchApi {
    @GET
    Observable<String> prefetchForGet(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);

    @FormUrlEncoded
    @POST
    Observable<String> prefetchForPost(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);
}
