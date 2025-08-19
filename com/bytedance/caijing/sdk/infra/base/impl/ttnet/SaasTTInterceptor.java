package com.bytedance.caijing.sdk.infra.base.impl.ttnet;

import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PlugInSaasService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes35.dex */
public class SaasTTInterceptor implements Interceptor {
    public final ALogService a;
    public final PlugInSaasService b;

    public SaasTTInterceptor() {
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        this.a = (ALogService) cJServiceManager.getService(ALogService.class);
        this.b = (PlugInSaasService) cJServiceManager.getService(PlugInSaasService.class);
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        for (Header header : request.getHeaders()) {
            if (this.b.hasEnvHeader(header.getName())) {
                if (this.b.isSaasRequest(header.getValue())) {
                    ALogService aLogService = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SaasTTInterceptor check is isSaasRequest, url is ");
                    sb.append(request.getUrl());
                    aLogService.i("Saas", StringBuilderCache.release(sb));
                    return chain.proceed(LIZ(request, true));
                }
                if (this.b.isSaasJsbRequest(header.getValue())) {
                    ALogService aLogService2 = this.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SaasTTInterceptor check is isSaasJsbRequest, url is ");
                    sb2.append(request.getUrl());
                    aLogService2.i("Saas", StringBuilderCache.release(sb2));
                    return chain.proceed(LIZ(request, false));
                }
                ALogService aLogService3 = this.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SaasTTInterceptor check is not saas request, url is ");
                sb3.append(request.getUrl());
                aLogService3.i("Saas", StringBuilderCache.release(sb3));
                return chain.proceed(request);
            }
        }
        if (this.b.checkIsCaijingSaasEnv()) {
            ALogService aLogService4 = this.a;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("SaasTTInterceptor check is caijing sdk saas request, url is ");
            sb4.append(request.getUrl());
            aLogService4.i("Saas", StringBuilderCache.release(sb4));
            return chain.proceed(LIZ(request, true));
        }
        ALogService aLogService5 = this.a;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("SaasTTInterceptor check is not caijing sdk saas request, url is ");
        sb5.append(request.getUrl());
        aLogService5.i("Saas", StringBuilderCache.release(sb5));
        return chain.proceed(request);
    }

    public final Request LIZ(Request request, boolean z) {
        String url = request.getUrl();
        if (z) {
            url = this.b.getSaasUrl(url);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(request.getHeaders());
        for (Map.Entry<String, String> entry : this.b.getSaasHeaders().entrySet()) {
            arrayList.add(new Header(entry.getKey(), entry.getValue()));
        }
        ALogService aLogService = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaasTTInterceptor send saas request, url is ");
        sb.append(url);
        aLogService.i("Saas", StringBuilderCache.release(sb));
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.url(url);
        builderNewBuilder.headers(arrayList);
        return builderNewBuilder.build();
    }
}
