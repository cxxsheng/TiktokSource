package com.ss.android.ugc.aweme.hamlet.impl.net;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class HamletHeaderInjector implements Interceptor {
    public void LIZ(List<Header> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        ArrayList arrayList = new ArrayList(request.getHeaders());
        LIZ(arrayList);
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.headers(arrayList);
        SsResponse<?> ssResponseProceed = chain.proceed(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
