package com.ss.android.ugc.aweme.net.interceptor;

import X.C783580Uhl;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ApiCheckInterceptorTTNet implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        C783580Uhl c783580Uhl = C783580Uhl.LIZ;
        Intrinsics.checkNotNullExpressionValue(request.getUrl(), "getUrl(...)");
        c783580Uhl.getClass();
        boolean z = C783580Uhl.LIZIZ;
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
