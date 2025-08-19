package com.bytedance.apm.ttnet;

import X.C1284570jQK;
import X.C1286200jSx;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;

/* loaded from: classes21.dex */
public class TTNetSampleInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        if (ListUtils.isEmpty(request.headers("x-tt-trace-log"))) {
            C1284570jQK c1284570jQK = C1286200jSx.LIZ;
            if (c1284570jQK.u) {
                if (c1284570jQK.LJIIJ() && c1284570jQK.j) {
                    return chain.proceed(LIZ("01", request));
                }
                if (c1284570jQK.i == 1 && c1284570jQK.j) {
                    return chain.proceed(LIZ("02", request));
                }
            }
        }
        return chain.proceed(request);
    }

    public static Request LIZ(String str, Request request) {
        ArrayList arrayList = new ArrayList(request.getHeaders());
        Request.Builder builderNewBuilder = request.newBuilder();
        arrayList.add(new Header("x-tt-trace-log", str));
        builderNewBuilder.headers(arrayList);
        return builderNewBuilder.build();
    }
}
