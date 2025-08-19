package com.bytedance.apm.agent.instrumentation;

import X.C1286210jSy;
import X.C1A6O;
import com.GlobalProxyLancet;
import okhttp3.OkHttpClient;

/* loaded from: classes41.dex */
public class OkHttp3Instrumentation {
    public static OkHttpClient init() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new C1286210jSy());
        builder.eventListenerFactory(new C1A6O(null));
        return GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
    }

    public static OkHttpClient build(OkHttpClient.Builder builder) {
        OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
        builder.addInterceptor(new C1286210jSy());
        builder.eventListenerFactory(new C1A6O(okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build.eventListenerFactory()));
        return GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
    }
}
