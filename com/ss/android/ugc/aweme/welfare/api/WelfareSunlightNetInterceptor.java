package com.ss.android.ugc.aweme.welfare.api;

import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.http.RequestContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class WelfareSunlightNetInterceptor implements Interceptor {
    public final int a;

    public WelfareSunlightNetInterceptor() {
        this(5);
    }

    public WelfareSunlightNetInterceptor(int i) {
        this.a = i;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        BaseRequestContext baseRequestContext;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Object extraInfo = request.getExtraInfo();
        if (extraInfo == null) {
            extraInfo = new RequestContext();
            request.setExtraInfo(extraInfo);
        }
        if ((extraInfo instanceof BaseRequestContext) && (baseRequestContext = (BaseRequestContext) extraInfo) != null) {
            baseRequestContext.protect_timeout = this.a * 1000;
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
