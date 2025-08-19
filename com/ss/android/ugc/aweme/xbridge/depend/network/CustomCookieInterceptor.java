package com.ss.android.ugc.aweme.xbridge.depend.network;

import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.http.RequestContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CustomCookieInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Object requestContext;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (request == null || (requestContext = request.getExtraInfo()) == null) {
            requestContext = new RequestContext();
            if (request != null) {
                request.setExtraInfo(requestContext);
            }
        }
        if (requestContext instanceof BaseRequestContext) {
            ((BaseRequestContext) requestContext).isCustomizedCookie = true;
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
