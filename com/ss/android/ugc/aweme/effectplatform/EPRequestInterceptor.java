package com.ss.android.ugc.aweme.effectplatform;

import X.C2316521FfD;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* loaded from: classes21.dex */
public final class EPRequestInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        HttpUrl httpUrl = HttpUrl.parse(request.getUrl());
        if (httpUrl != null) {
            HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
            builderNewBuilder.setQueryParameter("channel", C2316521FfD.LJJLIIIJJI());
            String string = builderNewBuilder.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Request.Builder builderNewBuilder2 = request.newBuilder();
            builderNewBuilder2.url(string);
            request = builderNewBuilder2.build();
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
