package com.bytedance.locallife.biz.common.request;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes21.dex */
public final class CustomHeaderRequestInterceptor implements Interceptor {
    public final Map<String, String> a;

    public CustomHeaderRequestInterceptor() {
        this(null);
    }

    public CustomHeaderRequestInterceptor(Map<String, String> map) {
        this.a = map;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Request request;
        Unit unit;
        Request requestLIZ;
        if (chain != null) {
            request = chain.request();
        } else {
            request = null;
        }
        Map<String, String> map = this.a;
        if (request == null) {
            requestLIZ = null;
        } else {
            MutableRequest mutableRequest = new MutableRequest(request);
            if (map != null) {
                try {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        mutableRequest.LIZJ.LJFF(entry.getKey(), entry.getValue());
                    }
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.biz.com.req1.cus31", "hre", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            requestLIZ = mutableRequest.LIZ();
        }
        if (chain == null) {
            return null;
        }
        return chain.proceed(requestLIZ);
    }
}
