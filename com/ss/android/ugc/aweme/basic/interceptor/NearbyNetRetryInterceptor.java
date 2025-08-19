package com.ss.android.ugc.aweme.basic.interceptor;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class NearbyNetRetryInterceptor implements Interceptor {
    public boolean a;

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.a = false;
        Request element = chain.request();
        try {
            Intrinsics.checkNotNullExpressionValue(element, "element");
            objCreateFailure = chain.proceed(element);
            Intrinsics.checkNotNullExpressionValue(objCreateFailure, "proceed(...)");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.int2.nea140", "int", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1873isSuccessimpl(objCreateFailure)) {
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) instanceof ApiServerException) {
                CrashlyticsWrapper.log("NearbyNetRetry", "not retry, service api error");
                ResultKt.throwOnFailure(objCreateFailure);
                return (SsResponse) objCreateFailure;
            }
            Request request = chain.request();
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl == null) {
                thM1869exceptionOrNullimpl = new IllegalStateException("unreasonable");
            }
            Request.Builder builderLIZ = LIZ(request, thM1869exceptionOrNullimpl);
            if (builderLIZ != null) {
                Request requestBuild = builderLIZ.build();
                CrashlyticsWrapper.log("NearbyNetRetry", O.C("retry ", requestBuild.getPath()));
                this.a = true;
                SsResponse<?> ssResponseProceed = chain.proceed(requestBuild);
                Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
                return ssResponseProceed;
            }
        }
        ResultKt.throwOnFailure(objCreateFailure);
        return (SsResponse) objCreateFailure;
    }

    public Request.Builder LIZ(Request request, Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (request != null) {
            return request.newBuilder();
        }
        return null;
    }
}
