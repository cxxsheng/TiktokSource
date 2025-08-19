package com.bytedance.ttnet.retrofit;

import X.InterfaceC1292740jdV;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.ttnet.HttpClient;

/* loaded from: classes35.dex */
public class SsRetrofitClient implements Client {
    @Override // com.bytedance.retrofit2.client.Client
    public SsCall newSsCall(Request request) {
        boolean z;
        if (request.getExtraInfo() instanceof BaseRequestContext) {
            z = ((BaseRequestContext) request.getExtraInfo()).force_use_okhttp;
        } else {
            z = false;
        }
        InterfaceC1292740jdV httpClient = HttpClient.getHttpClient(request.getUrl(), z);
        if (httpClient != null) {
            return httpClient.newSsCall(request);
        }
        return null;
    }
}
