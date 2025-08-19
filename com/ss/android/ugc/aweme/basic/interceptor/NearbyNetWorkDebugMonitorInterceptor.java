package com.ss.android.ugc.aweme.basic.interceptor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyNetWorkDebugMonitorInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            objCreateFailure = chain.proceed(chain.request());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.int2.nea107", "int", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        ResultKt.throwOnFailure(objCreateFailure);
        SsResponse<?> ssResponse = (SsResponse) objCreateFailure;
        CrashlyticsWrapper.log("NearbyNetWorkDebug", chain.metrics().getRetrofitLog());
        CrashlyticsWrapper.log("NearbyNetWorkDebug", FormatExtensionKtKt.toJSONString(chain.metrics().getRealChainInterceptorTimingInfo()));
        Intrinsics.checkNotNull(ssResponse);
        return ssResponse;
    }
}
