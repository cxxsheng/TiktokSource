package com.bytedance.android.shopping.abscontainer.arch.platform.net;

import X.C02MT;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes53.dex */
public interface PlatformHttpRequestAPI {
    @GET
    Object get(@Url String str, @Body Map<String, Object> map, Continuation<? super SsResponse<C02MT>> continuation);

    @POST
    Object post(@Url String str, @Body Map<String, Object> map, Continuation<? super SsResponse<C02MT>> continuation);
}
