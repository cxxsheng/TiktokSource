package com.ss.android.ugc.aweme.feed.api;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes53.dex */
public class FeedCompoundInterceptor implements Interceptor {
    static {
        UUID.randomUUID().toString();
        new AtomicInteger(-1);
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        return chain.proceed(chain.request());
    }
}
