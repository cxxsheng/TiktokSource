package com.ss.android.ugc.aweme.feed.api;

import X.C01EK;
import X.C1269920j2h;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedByteArray;
import okhttp3.HttpUrl;

/* loaded from: classes21.dex */
public final class FeedLightLocationInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String strQueryParameter;
        TypedByteArray typedByteArrayLIZ;
        if (chain == null) {
            return null;
        }
        Request request = chain.request();
        HttpUrl httpUrl = HttpUrl.parse(request.getUrl());
        if (httpUrl != null && (strQueryParameter = httpUrl.queryParameter("pull_type")) != null && (typedByteArrayLIZ = C1269920j2h.LIZ(3, strQueryParameter, request)) != null) {
            Request.Builder builderNewBuilder = chain.request().newBuilder();
            builderNewBuilder.method(request.getMethod(), typedByteArrayLIZ);
            request = builderNewBuilder.build();
        }
        if (C01EK.LIZ()) {
            return chain.proceedWithoutHook(request);
        }
        return chain.proceed(request);
    }
}
