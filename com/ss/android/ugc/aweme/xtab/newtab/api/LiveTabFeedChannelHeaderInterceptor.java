package com.ss.android.ugc.aweme.xtab.newtab.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class LiveTabFeedChannelHeaderInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            Request request = chain.request();
            ArrayList arrayList = new ArrayList(request.getHeaders());
            arrayList.add(new Header("Content-Type", "application/json; charset=utf-8"));
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.headers(arrayList);
            SsResponse<?> ssResponseProceed = chain.proceed(builderNewBuilder.build());
            Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
            return ssResponseProceed;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xt.new10.api.liv464", "int", "java/lang/Throwable", ProfileManager.VERSION);
            throw th;
        }
    }
}
