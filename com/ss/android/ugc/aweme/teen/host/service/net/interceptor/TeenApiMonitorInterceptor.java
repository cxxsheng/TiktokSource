package com.ss.android.ugc.aweme.teen.host.service.net.interceptor;

import X.C1223020hp3;
import X.C1311290k7Q;
import X.C5638021p;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class TeenApiMonitorInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        List<Regex> list = C5638021p.LIZ;
        Intrinsics.checkNotNull(request);
        if (!C5638021p.LIZ(request)) {
            SsResponse<?> ssResponseProceed = chain.proceed(request);
            Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
            return ssResponseProceed;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            SsResponse<?> ssResponseProceed2 = chain.proceed(request);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            HashMap map = new HashMap();
            String path = request.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "search", false, 2, (Object) null)) {
                C1223020hp3 c1223020hp3 = C1223020hp3.LIZIZ;
                Intrinsics.checkNotNull(ssResponseProceed2);
                map.putAll(c1223020hp3.getSearchNetQualityParams(request, ssResponseProceed2));
            }
            C1311290k7Q.LIZLLL(jElapsedRealtime2, request, ssResponseProceed2, null, map);
            Intrinsics.checkNotNull(ssResponseProceed2);
            return ssResponseProceed2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.hos.se.ne.int2.tee90", "int", "java/lang/Throwable", ProfileManager.VERSION);
            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            int i = C1311290k7Q.LIZ;
            C1311290k7Q.LIZLLL(jElapsedRealtime3, request, null, th, new HashMap());
            throw th;
        }
    }
}
