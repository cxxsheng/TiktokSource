package com.ss.android.ugc.aweme.search.api.network;

import X.C1181130gjU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.FormBody;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes21.dex */
public final class SearchRequestInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        try {
            LIZ(request);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.api.n.sea436", "int", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
        Intrinsics.checkNotNull(ssResponseProceed);
        return ssResponseProceed;
    }

    public final void LIZ(Request request) {
        String string;
        String retrofitLog;
        if (request == null) {
            return;
        }
        HashMap map = new HashMap();
        String host = request.getHost();
        String str = "";
        if (host == null) {
            host = "";
        }
        map.put("host", host);
        RequestBody requestBody = request.getRequestBody();
        if (requestBody instanceof FormBody) {
            FormBody formBody = (FormBody) requestBody;
            HashMap map2 = new HashMap();
            int size = formBody.size();
            if (size >= 0) {
                int i = 0;
                while (true) {
                    map2.put(formBody.encodedName(i), formBody.encodedValue(i));
                    if (i == size) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            string = map2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else if (!(requestBody instanceof MultipartBody)) {
            string = "";
        } else {
            string = ((MultipartBody) requestBody).parts().toString();
        }
        map.put("requestBody", string);
        RetrofitMetrics metrics = request.getMetrics();
        if (metrics != null && (retrofitLog = metrics.getRetrofitLog()) != null) {
            str = retrofitLog;
        }
        map.put("retrofitLog", str);
        map.put("method", request.getMethod());
        map.put("url", request.getUrl());
        String string2 = map.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        C1181130gjU.LIZ("SearchNetworkRequest", string2);
    }
}
