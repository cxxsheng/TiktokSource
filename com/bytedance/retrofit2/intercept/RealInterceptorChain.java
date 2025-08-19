package com.bytedance.retrofit2.intercept;

import X.C1292560jdD;
import X.C1292570jdE;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;

/* loaded from: classes21.dex */
public class RealInterceptorChain implements Interceptor.Chain {
    public static volatile boolean proceedWithoutHookEnabled;
    public static boolean sLogObjectRefineEnabled;
    public final Call call;
    public int calls;
    public final int index;
    public final List<Interceptor> interceptors;
    public final Request prevRequest;

    @Override // com.bytedance.retrofit2.intercept.Interceptor.Chain
    public SsResponse proceed(Request request) {
        return com_bytedance_retrofit2_intercept_RealInterceptorChain_com_ss_android_ugc_aweme_lancet_network_ApiTimeLancet_proceed(this, request);
    }

    public static boolean isProceedWithoutHookEnabled() {
        return proceedWithoutHookEnabled;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor.Chain
    public Call call() {
        return this.call;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor.Chain
    public Request request() {
        return this.prevRequest;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor.Chain
    public RetrofitMetrics metrics() {
        return this.prevRequest.getMetrics();
    }

    public static void setLogObjectRefineEnabled(boolean z) {
        sLogObjectRefineEnabled = z;
    }

    public static void setProceedWithoutHookEnabled(boolean z) {
        proceedWithoutHookEnabled = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.retrofit2.SsResponse com_bytedance_retrofit2_intercept_RealInterceptorChain__proceed$___twin___(com.bytedance.retrofit2.client.Request r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.retrofit2.intercept.RealInterceptorChain.com_bytedance_retrofit2_intercept_RealInterceptorChain__proceed$___twin___(com.bytedance.retrofit2.client.Request):com.bytedance.retrofit2.SsResponse");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0128  */
    @Override // com.bytedance.retrofit2.intercept.Interceptor.Chain
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.retrofit2.SsResponse proceedWithoutHook(com.bytedance.retrofit2.client.Request r9) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.retrofit2.intercept.RealInterceptorChain.proceedWithoutHook(com.bytedance.retrofit2.client.Request):com.bytedance.retrofit2.SsResponse");
    }

    public static SsResponse com_bytedance_retrofit2_intercept_RealInterceptorChain_com_ss_android_ugc_aweme_lancet_network_ApiTimeLancet_proceed(RealInterceptorChain realInterceptorChain, Request request) throws Throwable {
        RetrofitMetrics metrics = request.getMetrics();
        SsResponse ssResponseCom_bytedance_retrofit2_intercept_RealInterceptorChain__proceed$___twin___ = realInterceptorChain.com_bytedance_retrofit2_intercept_RealInterceptorChain__proceed$___twin___(request);
        if (Integer.valueOf(realInterceptorChain.index).intValue() == 0 && ssResponseCom_bytedance_retrofit2_intercept_RealInterceptorChain__proceed$___twin___.raw() != null && (ssResponseCom_bytedance_retrofit2_intercept_RealInterceptorChain__proceed$___twin___.raw().getExtraInfo() instanceof BaseHttpRequestInfo)) {
            BaseHttpRequestInfo baseHttpRequestInfo = (BaseHttpRequestInfo) ssResponseCom_bytedance_retrofit2_intercept_RealInterceptorChain__proceed$___twin___.raw().getExtraInfo();
            if (baseHttpRequestInfo.requestEnd > 0) {
                C1292570jdE.LIZ.getClass();
                C1292560jdD.LIZIZ(request, baseHttpRequestInfo, metrics);
            }
        }
        return ssResponseCom_bytedance_retrofit2_intercept_RealInterceptorChain__proceed$___twin___;
    }

    public RealInterceptorChain(List<Interceptor> list, int i, Request request, Call call) {
        this.interceptors = list;
        this.index = i;
        this.prevRequest = request;
        this.call = call;
    }
}
