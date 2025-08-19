package com.ss.android.ugc.aweme.feed.api;

import X.C01EK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;

/* loaded from: classes13.dex */
public final class DetectInterceptor implements Interceptor {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Request request;
        if (chain != null) {
            request = chain.request();
        } else {
            request = null;
        }
        try {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.api.det33", "int", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (C01EK.LIZ()) {
            if (chain == null) {
                return null;
            }
            return chain.proceedWithoutHook(request);
        }
        if (chain == null) {
            return null;
        }
        return chain.proceed(request);
    }
}
