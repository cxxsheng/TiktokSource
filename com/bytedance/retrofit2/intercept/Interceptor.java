package com.bytedance.retrofit2.intercept;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;

/* loaded from: classes3.dex */
public interface Interceptor {

    /* loaded from: classes21.dex */
    public interface Chain {
        Call call();

        RetrofitMetrics metrics();

        SsResponse proceed(Request request);

        SsResponse proceedWithoutHook(Request request);

        Request request();
    }

    SsResponse intercept(Chain chain);
}
