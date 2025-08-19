package com.bytedance.shoppingIconwidget;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AuthorizationInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        List<Header> headers;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        ArrayList arrayList = new ArrayList();
        if (request != null && (headers = request.getHeaders()) != null) {
            arrayList.addAll(headers);
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.headers(arrayList);
        Request requestBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(requestBuild, "origin.newBuilder().headers(headers).build()");
        SsResponse<?> ssResponseProceed = chain.proceed(requestBuild);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "chain.proceed(request)");
        return ssResponseProceed;
    }
}
