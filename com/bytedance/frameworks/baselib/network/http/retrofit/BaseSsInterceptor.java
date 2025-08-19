package com.bytedance.frameworks.baselib.network.http.retrofit;

import X.C1292770jdY;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.intercept.RealInterceptorChain;
import com.bytedance.retrofit2.ttnet.TTInternalInterceptor;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes21.dex */
public class BaseSsInterceptor implements TTInternalInterceptor {
    public void processAfterReceiveResponse(Request request, SsResponse ssResponse) {
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) {
        SsResponse ssResponseProceed;
        Request requestProcessBeforeSendRequest = processBeforeSendRequest(chain.request());
        if (RealInterceptorChain.isProceedWithoutHookEnabled()) {
            ssResponseProceed = chain.proceedWithoutHook(requestProcessBeforeSendRequest);
        } else {
            ssResponseProceed = chain.proceed(requestProcessBeforeSendRequest);
        }
        processAfterReceiveResponse(requestProcessBeforeSendRequest, ssResponseProceed);
        return ssResponseProceed;
    }

    public Request processBeforeSendRequest(Request request) {
        String strFilterUrl;
        if (NetworkParams.getEnableMainThreadCheck() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            throw new IOException("You must not send request on main thread");
        }
        if (request == null) {
            return null;
        }
        try {
            URL url = new URL(request.getUrl());
            if ("http".equals(url.getProtocol())) {
                NetworkParams.monitorApiHttp(url.getHost(), url.getPath(), false, request.getMetrics());
            }
        } catch (MalformedURLException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.retrofit.BaseSsInterceptor", "processBeforeSendRequest", "java/net/MalformedURLException", ProfileManager.VERSION);
        }
        String url2 = request.getUrl();
        if (request.getExtraInfo() instanceof BaseRequestContext) {
            strFilterUrl = NetworkParams.filterUrl(url2, (BaseRequestContext) request.getExtraInfo(), request.getMetrics());
        } else {
            strFilterUrl = NetworkParams.filterUrl(url2, request.getMetrics());
        }
        if (request.getUrl().startsWith("https:") && strFilterUrl.startsWith("http:")) {
            try {
                URL url3 = new URL(strFilterUrl);
                NetworkParams.monitorApiHttp(url3.getHost(), url3.getPath(), true, request.getMetrics());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.retrofit.BaseSsInterceptor", "processBeforeSendRequest", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (request.isAddCommonParam()) {
            C1292770jdY.LIZ().getClass();
            strFilterUrl = tryAddCommonParams(strFilterUrl, request.getMetrics());
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.url(strFilterUrl);
        return builderNewBuilder.build();
    }

    private String tryAddCommonParams(String str, RetrofitMetrics retrofitMetrics) {
        try {
            str = NetworkParams.addCommonParams(str, true, retrofitMetrics);
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.retrofit.BaseSsInterceptor", "tryAddCommonParams", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return str;
        }
    }
}
