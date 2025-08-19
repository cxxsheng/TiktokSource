package com.bytedance.android.livesdk.scene;

import X.C461690Hwq;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class LiveSceneManager$createIntercepter$1 implements Interceptor {
    public static final LiveSceneManager$createIntercepter$1 a = new LiveSceneManager$createIntercepter$1();

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        String str = C461690Hwq.LIZ;
        boolean z = false;
        if (str != null && str.length() != 0) {
            Request request = chain.request();
            Intrinsics.checkNotNullExpressionValue(request, "request(...)");
            ArrayList arrayList = new ArrayList();
            String str2 = C461690Hwq.LIZIZ;
            if (str2 == null || str2.length() == 0) {
                z = true;
            }
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("s1:");
                sb.append(C461690Hwq.LIZ);
                sb.append(",s2:");
                sb.append(C461690Hwq.LIZIZ);
                arrayList.add(new Header("X-Webcast-Tag", StringBuilderCache.release(sb)));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("s1:");
                sb2.append(C461690Hwq.LIZ);
                arrayList.add(new Header("X-Webcast-Tag", StringBuilderCache.release(sb2)));
            }
            List<Header> headers = request.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "getHeaders(...)");
            arrayList.addAll(headers);
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.headers(arrayList);
            Request requestBuild = builderNewBuilder.build();
            Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
            return chain.proceed(requestBuild);
        }
        return chain.proceed(chain.request());
    }
}
