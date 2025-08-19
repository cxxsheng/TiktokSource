package com.ss.android.ugc.aweme.videomanage.interceptor;

import X.C0GHI;
import X.C1G59;
import X.C765500Tth;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import okhttp3.HttpUrl;

/* loaded from: classes21.dex */
public class XGCommonParamsInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        HttpUrl.Builder builderNewBuilder = HttpUrl.parse(request.getUrl()).newBuilder();
        try {
            builderNewBuilder.addQueryParameter("aid", C765500Tth.LIZ() + "");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid119.int2.xgc", "int", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                C1G59.LJIIIZ(C0GHI.LIZIZ, new Exception("addQueryParameter  XGCommonParamsInterceptor"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid119.int2.xgc", "int", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        String string = builderNewBuilder.build().toString();
        Request.Builder builderNewBuilder2 = request.newBuilder();
        builderNewBuilder2.url(string);
        return chain.proceed(builderNewBuilder2.build());
    }
}
