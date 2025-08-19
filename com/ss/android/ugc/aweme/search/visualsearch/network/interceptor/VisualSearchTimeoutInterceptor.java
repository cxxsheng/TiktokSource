package com.ss.android.ugc.aweme.search.visualsearch.network.interceptor;

import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.http.RequestContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class VisualSearchTimeoutInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        BaseRequestContext baseRequestContext;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (request != null) {
            Object extraInfo = request.getExtraInfo();
            if (extraInfo == null) {
                extraInfo = new RequestContext();
                request.setExtraInfo(extraInfo);
            }
            if ((extraInfo instanceof BaseRequestContext) && (baseRequestContext = (BaseRequestContext) extraInfo) != null) {
                baseRequestContext.protect_timeout = 12000L;
                baseRequestContext.socket_connect_timeout = 12000L;
                baseRequestContext.socket_read_timeout = 12000L;
                baseRequestContext.socket_write_timeout = 12000L;
            }
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
