package com.bytedance.caijing.sdk.infra.base.impl.okhttp;

import okhttp3.Interceptor;
import okhttp3.Response;

/* loaded from: classes3.dex */
public final class OKHttpServiceImpl$generateOKHttpInterceptor$1 implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        return chain.proceed(chain.request());
    }
}
