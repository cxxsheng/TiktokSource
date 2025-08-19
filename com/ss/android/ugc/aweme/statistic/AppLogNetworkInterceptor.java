package com.ss.android.ugc.aweme.statistic;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AppLogNetworkInterceptor implements Interceptor {
    public static final AppLogNetworkInterceptor a = new AppLogNetworkInterceptor();

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Intrinsics.checkNotNullExpressionValue(request, "request(...)");
        try {
            SsResponse<?> ssResponseProceed = chain.proceed(request);
            IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
            Intrinsics.checkNotNull(ssResponseProceed);
            iRouteMonitorApiLJJJJLL.LJJIIZI(ssResponseProceed);
            return ssResponseProceed;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sta4.app67", "noapplres1", "java/lang/Throwable", ProfileManager.VERSION);
            throw th;
        }
    }
}
