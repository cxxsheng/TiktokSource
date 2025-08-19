package com.ss.android.ugc.aweme.effectplatform;

import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class EPTCColorDropInterceptor implements Interceptor {
    public final boolean a;
    public final Set<String> b;
    public final Function0<Integer> c;
    public final EPTCColorDropInterceptor$provider$1 d;

    public EPTCColorDropInterceptor() {
        this(false, 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r7) {
        /*
            r6 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.retrofit2.client.Request r2 = r7.request()
            java.lang.String r0 = r2.getUrl()
            okhttp3.HttpUrl r1 = okhttp3.HttpUrl.parse(r0)
            com.bytedance.retrofit2.client.Request$Builder r5 = r2.newBuilder()
            if (r1 == 0) goto L5f
            boolean r0 = r6.a
            if (r0 != 0) goto L34
            java.util.Set<java.lang.String> r0 = r6.b
            if (r0 == 0) goto L5f
            java.net.URL r0 = r1.url()
            java.lang.String r1 = r0.getPath()
            java.lang.String r0 = "getPath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Set<java.lang.String> r0 = r6.b
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L5f
        L34:
            com.ss.android.ugc.quota.BDNetworkTagManager r1 = com.ss.android.ugc.quota.BDNetworkTagManager.getInstance()
            com.ss.android.ugc.aweme.effectplatform.EPTCColorDropInterceptor$provider$1 r0 = r6.d
            android.util.Pair r4 = r1.buildBDNetworkTag(r0)
            java.lang.String r0 = "buildBDNetworkTag(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.util.LinkedList r3 = new java.util.LinkedList
            java.util.List r0 = r2.getHeaders()
            r3.<init>(r0)
            com.bytedance.retrofit2.client.Header r2 = new com.bytedance.retrofit2.client.Header
            java.lang.Object r1 = r4.first
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r4.second
            java.lang.String r0 = (java.lang.String) r0
            r2.<init>(r1, r0)
            r3.add(r2)
            r5.headers(r3)
        L5f:
            com.bytedance.retrofit2.client.Request r0 = r5.build()
            com.bytedance.retrofit2.SsResponse r1 = r7.proceed(r0)
            java.lang.String r0 = "proceed(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.effectplatform.EPTCColorDropInterceptor.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.effectplatform.EPTCColorDropInterceptor$provider$1] */
    public EPTCColorDropInterceptor(boolean z, int i) {
        AFLambdaS323S0000000_25 requestTriggerTypeProvider;
        z = (i & 1) != 0 ? false : z;
        if ((i & 4) != 0) {
            requestTriggerTypeProvider = AFLambdaS323S0000000_25.get$arr$(229);
        } else {
            requestTriggerTypeProvider = null;
        }
        Intrinsics.checkNotNullParameter(requestTriggerTypeProvider, "requestTriggerTypeProvider");
        this.a = z;
        this.b = null;
        this.c = requestTriggerTypeProvider;
        this.d = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.effectplatform.EPTCColorDropInterceptor$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return this.LIZ.c.invoke().intValue();
            }
        };
    }
}
