package com.bytedance.caijing.sdk.infra.base.impl.ttnet;

import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PluginPayWithoutLoginService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class CJPayWithoutLoginTTInterceptor implements Interceptor {
    public final ALogService a;
    public PluginPayWithoutLoginService b;

    public CJPayWithoutLoginTTInterceptor() {
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        this.a = (ALogService) cJServiceManager.getService(ALogService.class);
        this.b = (PluginPayWithoutLoginService) cJServiceManager.getService(PluginPayWithoutLoginService.class);
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        PluginPayWithoutLoginService pluginPayWithoutLoginService = (PluginPayWithoutLoginService) CJServiceManager.INSTANCE.getService(PluginPayWithoutLoginService.class);
        this.b = pluginPayWithoutLoginService;
        if (pluginPayWithoutLoginService != null && pluginPayWithoutLoginService.isPayWithoutLoginEnv()) {
            ALogService aLogService = this.a;
            if (aLogService != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CJPayWithoutLoginTTInterceptor check is isSaasRequest, url is ");
                sb.append(request.getUrl());
                aLogService.i("pay_without_login", StringBuilderCache.release(sb));
            }
            ArrayList arrayList = new ArrayList();
            List<Header> headers = request.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "getHeaders(...)");
            arrayList.addAll(headers);
            for (Map.Entry<String, String> entry : pluginPayWithoutLoginService.getPayWithoutLoginHeaders().entrySet()) {
                arrayList.add(new Header(entry.getKey(), entry.getValue()));
            }
            Request.Builder builderNewBuilder = chain.request().newBuilder();
            builderNewBuilder.headers(arrayList);
            SsResponse<?> ssResponseProceed = chain.proceed(builderNewBuilder.build());
            Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
            return ssResponseProceed;
        }
        SsResponse<?> ssResponseProceed2 = chain.proceed(request);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed2, "proceed(...)");
        return ssResponseProceed2;
    }
}
