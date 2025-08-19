package com.ss.android.ugc.aweme.net.interceptor;

import X.C01EK;
import Y.AObjectS318S0100000_27;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* loaded from: classes21.dex */
public class TTNetInitInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        AwemePaasTargetUtilsKt.call(new AObjectS318S0100000_27(chain, 15));
        if (C01EK.LIZ()) {
            return chain.proceedWithoutHook(chain.request());
        }
        return chain.proceed(chain.request());
    }
}
