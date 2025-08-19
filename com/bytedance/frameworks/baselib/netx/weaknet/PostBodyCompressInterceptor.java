package com.bytedance.frameworks.baselib.netx.weaknet;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class PostBodyCompressInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request originRequest = chain.request();
        Intrinsics.checkNotNullExpressionValue(originRequest, "originRequest");
        if (Intrinsics.areEqual("POST", originRequest.getMethod())) {
            ArrayList arrayList = new ArrayList();
            List<Header> headers = originRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "originRequest.headers");
            arrayList.addAll(headers);
            arrayList.add(new Header("x-metasec-content-encoding", ProfileManager.VERSION));
            Request.Builder builderNewBuilder = originRequest.newBuilder();
            builderNewBuilder.headers(arrayList);
            SsResponse<?> ssResponseProceed = chain.proceed(builderNewBuilder.build());
            Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "chain.proceed(request)");
            return ssResponseProceed;
        }
        SsResponse<?> ssResponseProceed2 = chain.proceed(originRequest);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed2, "chain.proceed(originRequest)");
        return ssResponseProceed2;
    }
}
