package com.bytedance.sdk.xbridge.cn.runtime.utils;

import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import java.util.Map;

/* loaded from: classes26.dex */
public final class XDefaultHostNetworkDependImpl implements IHostNetworkDepend {
    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend
    public final Map<String, Object> getAPIParams() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.sdk.xbridge.cn.runtime.depend.XIRetrofit createRetrofit(java.lang.String r12, boolean r13) {
        /*
            r11 = this;
            java.lang.String r0 = "baseUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            X.0ji9 r2 = new X.0ji9
            com.bytedance.retrofit2.Retrofit$Builder r7 = new com.bytedance.retrofit2.Retrofit$Builder
            r7.<init>()
            r7.setEndpoint(r12)
            com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory r0 = com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory.create()
            r7.addConverterFactory(r0)
            com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor r0 = new com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor
            r0.<init>()
            r7.httpExecutor(r0)
            com.bytedance.ttnet.retrofit.SsInterceptor r0 = new com.bytedance.ttnet.retrofit.SsInterceptor
            r0.<init>()
            r7.addInterceptor(r0)
            if (r13 == 0) goto L7d
            X.0pgF r0 = new X.0pgF
            r0.<init>()
        L2d:
            r7.client(r0)
            r3 = 8400100(0x802ce4, float:1.1771047E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L78
            r1 = 0
            java.lang.Object[] r8 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L78
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Lcom/bytedance/retrofit2/Retrofit;"
            r10.<init>(r1, r0)
            r0 = -1781415142(0xffffffff95d1c31a, float:-8.4722244E-26)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 8400100(0x802ce4, float:1.1771047E-38)
            java.lang.String r5 = "com/bytedance/retrofit2/Retrofit$Builder"
            java.lang.String r6 = "build"
            java.lang.String r9 = "com.bytedance.retrofit2.Retrofit"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L78
            java.lang.Object r0 = r1.getReturnValue()
            com.bytedance.retrofit2.Retrofit r0 = (com.bytedance.retrofit2.Retrofit) r0
        L6f:
            java.lang.String r1 = "Builder()\n              …\n                .build()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r2.<init>(r0)
            return r2
        L78:
            com.bytedance.retrofit2.Retrofit r0 = r7.build()
            goto L6f
        L7d:
            X.0pgE r0 = new X.0pgE
            r0.<init>()
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.runtime.utils.XDefaultHostNetworkDependImpl.createRetrofit(java.lang.String, boolean):com.bytedance.sdk.xbridge.cn.runtime.depend.XIRetrofit");
    }
}
