package com.bytedance.ies.ugc.aweme.network.timeout;

import X.C01EK;
import X.C1292530jdA;
import X.C1292550jdC;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.http.RequestContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CommonTimeOutInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        BaseRequestContext baseRequestContext;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        C1292530jdA c1292530jdA = C1292550jdC.LIZ;
        if (c1292530jdA.LIZJ().contains(request.getPath())) {
            Object extraInfo = request.getExtraInfo();
            if (extraInfo == null) {
                extraInfo = new RequestContext();
                request.setExtraInfo(extraInfo);
            }
            if ((extraInfo instanceof BaseRequestContext) && (baseRequestContext = (BaseRequestContext) extraInfo) != null) {
                baseRequestContext.protect_timeout = c1292530jdA.LIZLLL();
                baseRequestContext.socket_connect_timeout = c1292530jdA.LIZ();
                baseRequestContext.socket_read_timeout = c1292530jdA.LJ();
                baseRequestContext.socket_write_timeout = c1292530jdA.LJFF();
            }
        }
        if (C01EK.LIZ()) {
            SsResponse<?> ssResponseProceedWithoutHook = chain.proceedWithoutHook(request);
            Intrinsics.checkNotNull(ssResponseProceedWithoutHook);
            return ssResponseProceedWithoutHook;
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        Intrinsics.checkNotNull(ssResponseProceed);
        return ssResponseProceed;
    }
}
