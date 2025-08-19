package com.ss.android.ugc.aweme.playlet.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletInnerRequestRetry;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class SeriesRequestRetryInterceptor implements Interceptor {
    public static final SeriesRequestRetryInterceptor a = new SeriesRequestRetryInterceptor();
    public static boolean b;

    public static int LIZ(String str) {
        if (str == null) {
            return 0;
        }
        try {
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "InternalErrorCode=", 0, false, 6, (Object) null);
            String strSubstring = str.substring(iLastIndexOf$default + 18, StringsKt__StringsKt.indexOf$default((CharSequence) str, ',', iLastIndexOf$default, false, 4, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return Integer.parseInt(strSubstring);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.api.SeriesRequestRetryInterceptor", "paint1ercod", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            return ((Number) objCreateFailure).intValue();
        }
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Object objCreateFailure;
        boolean zContains;
        Object obj;
        BaseResponse baseResponse;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (!Intrinsics.areEqual(request.getPath(), "/aweme/v1/series/aweme/")) {
            SsResponse<?> ssResponseProceed = chain.proceed(request);
            Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
            return ssResponseProceed;
        }
        int cronetInternalErrorCode = 0;
        b = false;
        try {
            objCreateFailure = chain.proceed(request);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.api.SeriesRequestRetryInterceptor", "int", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (((Boolean) PlayletInnerRequestRetry.LIZJ.getValue()).booleanValue()) {
            String message = null;
            Object objBody = null;
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = null;
                } else {
                    obj = objCreateFailure;
                }
                SsResponse ssResponse = (SsResponse) obj;
                if (ssResponse != null) {
                    objBody = ssResponse.body();
                }
                if ((objBody instanceof PlayletList) && (baseResponse = (BaseResponse) objBody) != null) {
                    int i = baseResponse.status_code;
                    zContains = ((List) PlayletInnerRequestRetry.LIZLLL.getValue()).contains(Integer.valueOf(i));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("series request failed statusCode = ");
                    sb.append(i);
                    sb.append(" canRetry = ");
                    sb.append(zContains);
                    ALog.i("SeriesRequestRetryInterceptor", StringBuilderCache.release(sb));
                }
            } else {
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl instanceof ApiServerException) {
                    cronetInternalErrorCode = ((ApiException) thM1869exceptionOrNullimpl).getErrorCode();
                    message = ((ApiServerException) thM1869exceptionOrNullimpl).getErrorMsg();
                } else {
                    if (thM1869exceptionOrNullimpl instanceof ApiException) {
                        cronetInternalErrorCode = ((ApiException) thM1869exceptionOrNullimpl).getErrorCode();
                    } else if (thM1869exceptionOrNullimpl instanceof CronetIOException) {
                        cronetInternalErrorCode = ((CronetIOException) thM1869exceptionOrNullimpl).getCronetInternalErrorCode();
                    }
                    if (thM1869exceptionOrNullimpl instanceof Exception) {
                        message = thM1869exceptionOrNullimpl.getMessage();
                    }
                }
                if (cronetInternalErrorCode == 0) {
                    try {
                        a.getClass();
                        cronetInternalErrorCode = LIZ(message);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pla2.api.SeriesRequestRetryInterceptor", "getFinalErrorCode", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                Lazy lazy = PlayletInnerRequestRetry.LJ;
                boolean zContains2 = ((List) lazy.getValue()).contains(Integer.valueOf(cronetInternalErrorCode));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("series request failed errorCode = ");
                sb2.append(cronetInternalErrorCode);
                sb2.append(" canRetry = ");
                sb2.append(zContains2);
                ALog.i("SeriesRequestRetryInterceptor", StringBuilderCache.release(sb2));
                zContains = ((List) lazy.getValue()).contains(Integer.valueOf(cronetInternalErrorCode));
            }
            if (zContains) {
                b = true;
                SsResponse<?> ssResponseProceed2 = chain.proceed(request.newBuilder().build());
                Intrinsics.checkNotNullExpressionValue(ssResponseProceed2, "proceed(...)");
                return ssResponseProceed2;
            }
        }
        ResultKt.throwOnFailure(objCreateFailure);
        Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrThrow(...)");
        return (SsResponse) objCreateFailure;
    }
}
