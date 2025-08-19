package com.bytedance.frameworks.baselib.network.http.retrofit;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.intercept.RealInterceptorChain;
import com.bytedance.retrofit2.ttnet.TTInternalInterceptor;

/* loaded from: classes21.dex */
public final class RequestVertifyInterceptor implements TTInternalInterceptor {
    private Request interceptofend(Request request) {
        if (request != null && !request.isResponseStreaming()) {
            return tryAddRequestVertifyParams(request);
        }
        return request;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) {
        Request requestInterceptofend = interceptofend(chain.request());
        if (RealInterceptorChain.isProceedWithoutHookEnabled()) {
            return chain.proceedWithoutHook(requestInterceptofend);
        }
        return chain.proceed(requestInterceptofend);
    }

    private Request tryAddRequestVertifyParams(Request request) {
        try {
            String strTryAddRequestVertifyParams = NetworkParams.tryAddRequestVertifyParams(request.getUrl(), request.isAddCommonParam(), request.getMetrics(), request.getBody());
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.url(strTryAddRequestVertifyParams);
            return builderNewBuilder.build();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.retrofit.RequestVertifyInterceptor", "tryAddRequestVertifyParams", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return request;
        }
    }
}
