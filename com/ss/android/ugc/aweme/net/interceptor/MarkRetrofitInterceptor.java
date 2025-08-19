package com.ss.android.ugc.aweme.net.interceptor;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class MarkRetrofitInterceptor implements Interceptor {
    public static final MarkRetrofitInterceptor a = new MarkRetrofitInterceptor();

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        builderNewBuilder.tag(MarkRetrofitInterceptor.class, this);
        SsResponse<?> ssResponseProceed = chain.proceed(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
